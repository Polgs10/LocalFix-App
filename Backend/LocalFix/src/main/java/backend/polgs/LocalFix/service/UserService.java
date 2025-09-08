package backend.polgs.LocalFix.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import backend.polgs.LocalFix.domain.entity.UserEntity;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.AuthResponse;
import backend.polgs.LocalFix.model.RegisterRequest;
import backend.polgs.LocalFix.model.UpdateUserRequest;
import backend.polgs.LocalFix.model.UserDetailsResponse;

public interface UserService {

    List<UserEntity> getAllUsers();

    ApiResponse<UserEntity> create(RegisterRequest registerRequest);

    ApiResponse<UserEntity> createWithImage(String userDataStr, MultipartFile profileImage);

    Boolean update(Long userId, UpdateUserRequest request);

    String getUsername(String email);

    Long getUserId(String username);

    UserDetailsResponse getUserDetails(Long userId);

    ApiResponse<Boolean> isProfessional(String username);

    ApiResponse<Long> getProfessionalIdByUsername(String username);
  
    AuthResponse login(String email, String password);

    boolean updateProfileImage(Long userId, String imagePath);
    
    String getProfileImagePath(Long userId);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    void deleteUser(Long userId);
}
