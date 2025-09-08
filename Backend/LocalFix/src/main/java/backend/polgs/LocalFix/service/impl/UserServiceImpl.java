package backend.polgs.LocalFix.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;

import backend.polgs.LocalFix.config.FileStorageService;
import backend.polgs.LocalFix.config.JwtUtil;
import backend.polgs.LocalFix.domain.entity.PersonalLocationEntity;
import backend.polgs.LocalFix.domain.entity.UserEntity;
import backend.polgs.LocalFix.domain.repository.ProfessionalRepository;
import backend.polgs.LocalFix.domain.repository.UserRepository;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.AuthResponse;
import backend.polgs.LocalFix.model.RegisterRequest;
import backend.polgs.LocalFix.model.UpdateUserRequest;
import backend.polgs.LocalFix.model.UserDetailsResponse;
import backend.polgs.LocalFix.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ProfessionalRepository professionalRepository;
    @Autowired
    private FileStorageService fileStorageService;
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean updateProfileImage(Long userId, String imagePath) {
        Optional<UserEntity> userOptional = userRepository.findById(userId);
        if (userOptional.isPresent()) {
            UserEntity user = userOptional.get();
            String oldFileName = user.getProfileImagePath();

            user.setProfileImagePath(imagePath);
            userRepository.save(user);

            if (oldFileName != null && !oldFileName.isEmpty() && !oldFileName.equals("default.png")) {
                fileStorageService.deleteFile(oldFileName);
            }

            return true;
        }
        return false;
    }

    @Override
    public String getProfileImagePath(Long userId) {
        return userRepository.findById(userId)
                .map(UserEntity::getProfileImagePath)
                .orElse(null);
    }

    @Override
    public String getUsername(String email) {
        return userRepository.findByEmail(email).map(UserEntity::getUsername).orElse(null);
    }

    @Override
    public List<UserEntity> getAllUsers() {
        return this.userRepository.findAll();
    }

    @Override
    public Long getUserId(String username) {
        return userRepository.findByUsername(username).map(UserEntity::getId).orElse(null);
    }

    @Override
    public ApiResponse<Boolean> isProfessional(String username){
        ApiResponse<Boolean> response = new ApiResponse<>(false, "Usuario creado correctamente", HttpStatus.OK.value());
        UserEntity userEntity = this.userRepository.findByUsername(username).orElseThrow(null);
        if (userEntity.getProfessional() != null){
            response = new ApiResponse<>(true, "Usuario creado correctamente", HttpStatus.OK.value());

        }
        return response;
    }

    @Override
    public ApiResponse<Long> getProfessionalIdByUsername(String username) {
        UserEntity userEntity = this.userRepository.findByUsername(username).orElseThrow(null);
        ApiResponse<Long> response = new ApiResponse<>(userEntity.getProfessional().getId(), "Usuario creado correctamente", HttpStatus.OK.value());

        return response;
    }

    @Override
    public UserDetailsResponse getUserDetails(Long userId) {
        UserEntity user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
                
        UserDetailsResponse response = new UserDetailsResponse();

        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setName(user.getName());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setPassword(user.getPassword());
        response.setDate(user.getDateRegistration().toString());
        response.setRatingCount(user.getRatings().size());
        response.setAverageRating(
            user.getRatings().stream()
                .mapToDouble(rating -> rating.getScore())
                .average()
                .orElse(0.0)
        );

        return response;
    }

    @Override
    public ApiResponse<UserEntity> create(RegisterRequest registerRequest) {
        UserEntity user = new UserEntity();
        PersonalLocationEntity personalLocation = new PersonalLocationEntity();
        user.setUsername(registerRequest.getUsername());
        user.setName(registerRequest.getName());
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(registerRequest.getPassword());
        user.setPhone(registerRequest.getPhone());

        personalLocation.setAddress(registerRequest.getAddress());
        personalLocation.setCity(registerRequest.getCity());
        personalLocation.setProvince(registerRequest.getProvince());
        personalLocation.setPostalCode(registerRequest.getPostalCode());
        personalLocation.setCountry(registerRequest.getCountry());

        user.setLocation(personalLocation);
        personalLocation.setUser(user);

        if (registerRequest.getProfileImagePath() != null) {
            user.setProfileImagePath(registerRequest.getProfileImagePath());
        }

        this.userRepository.save(user);

        ApiResponse<UserEntity> response = new ApiResponse<>(user, "Usuario creado correctamente", HttpStatus.OK.value());
        
        return response;
    }

    @Override
    public ApiResponse<UserEntity> createWithImage(String userDataStr, MultipartFile profileImage) {
        ApiResponse<UserEntity> response;
        try {

            ObjectMapper objectMapper = new ObjectMapper();
            RegisterRequest registerRequest = objectMapper.readValue(userDataStr, RegisterRequest.class);
            
            if (profileImage != null && !profileImage.isEmpty()) {
                String filePath = fileStorageService.storeFile(profileImage);
                registerRequest.setProfileImagePath(filePath);
            }
            
            UserEntity user = new UserEntity();
            PersonalLocationEntity personalLocation = new PersonalLocationEntity();
            user.setUsername(registerRequest.getUsername());
            user.setName(registerRequest.getName());
            user.setFirstName(registerRequest.getFirstName());
            user.setLastName(registerRequest.getLastName());
            user.setEmail(registerRequest.getEmail());
            user.setPassword(registerRequest.getPassword());
            user.setPhone(registerRequest.getPhone());

            personalLocation.setAddress(registerRequest.getAddress());
            personalLocation.setCity(registerRequest.getCity());
            personalLocation.setProvince(registerRequest.getProvince());
            personalLocation.setPostalCode(registerRequest.getPostalCode());
            personalLocation.setCountry(registerRequest.getCountry());

            user.setLocation(personalLocation);
            personalLocation.setUser(user);

            if (registerRequest.getProfileImagePath() != null) {
                user.setProfileImagePath(registerRequest.getProfileImagePath());
            }

            this.userRepository.save(user);

            response = new ApiResponse<>(user, "Usuario creado correctamente", HttpStatus.OK.value());
                return response;
            } catch (Exception e) {
                response = new ApiResponse<>(null, "Error al crear usuario", HttpStatus.OK.value());
            }
        
        return response; 
    }


    @Override
    public Boolean update(Long userId, UpdateUserRequest request) {
        UserEntity user = userRepository.findById(userId)
        .orElseThrow(() -> new EntityNotFoundException("User not found"));

        user.setName(request.getName());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            user.setPassword(request.getPassword());
        }

        if (user.getLocation() != null) {
            user.getLocation().setAddress(request.getAddress());
            user.getLocation().setCity(request.getCity());
            user.getLocation().setProvince(request.getProvince());
            user.getLocation().setPostalCode(request.getPostalCode());
            user.getLocation().setCountry(request.getCountry());
        }

        userRepository.save(user);

        return true;
    }

    @Override
    public AuthResponse login(String email, String password) {
        Optional<UserEntity> userOptional = userRepository.findByEmailAndPassword(email, password);
        
        if (userOptional.isEmpty()) {
            return null; // En lugar de lanzar excepción
        }
        
        UserEntity userEntity = userOptional.get();
        AuthResponse authResponse = new AuthResponse();
        authResponse.setAccessToken(this.jwtUtil.generateToken(userEntity.getUsername()));
        authResponse.setId(userEntity.getId());
        authResponse.setUsername(userEntity.getUsername());
        authResponse.setEmail(userEntity.getEmail());

        return authResponse;
    }

    @Override
    public boolean existsByUsername(String username) {
    return userRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    @Transactional
    public void deleteUser(Long userId) {
        Optional<UserEntity> userOptional = userRepository.findById(userId);
        if (userOptional.isPresent()) {
            UserEntity user = userOptional.get();
            
            if (user.getProfessional() != null) {
                this.fileStorageService.deleteFile(user.getProfessional().getBusinessImagePath());
                this.professionalRepository.delete(user.getProfessional());
            }
            
            this.fileStorageService.deleteFile(user.getProfileImagePath());

            userRepository.delete(user);
        }
    }
}
