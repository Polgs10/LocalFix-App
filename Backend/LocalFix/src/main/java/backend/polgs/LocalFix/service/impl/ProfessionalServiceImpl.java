package backend.polgs.LocalFix.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;

import backend.polgs.LocalFix.config.FileStorageService;
import backend.polgs.LocalFix.domain.entity.GuildEntity;
import backend.polgs.LocalFix.domain.entity.ProfessionalEntity;
import backend.polgs.LocalFix.domain.entity.ProfessionalLocationEntity;
import backend.polgs.LocalFix.domain.entity.RatingEntity;
import backend.polgs.LocalFix.domain.entity.UserEntity;
import backend.polgs.LocalFix.domain.repository.GuildRepository;
import backend.polgs.LocalFix.domain.repository.ProfessionalLocationRepository;
import backend.polgs.LocalFix.domain.repository.ProfessionalRepository;
import backend.polgs.LocalFix.domain.repository.UserRepository;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.ProfessionalDetailsResponse;
import backend.polgs.LocalFix.model.ProfessionalRequest;
import backend.polgs.LocalFix.model.ProfessionalResponse;
import backend.polgs.LocalFix.model.UpdateProfessionalRequest;
import backend.polgs.LocalFix.service.ProfessionalService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfessionalServiceImpl implements ProfessionalService {

    private final ProfessionalLocationRepository locationRepository;
    private final UserRepository userRepository;
    private final GuildRepository guildRepository;
    private final ProfessionalRepository professionalRepository;
    @Autowired
    private FileStorageService fileStorageService;

    @Override
    public boolean updateBusinessImage(Long professionalId, String imagePath) {
        Optional<ProfessionalEntity> professionalOptional = this.professionalRepository.findById(professionalId);
        if (professionalOptional.isPresent()) {
            ProfessionalEntity professional = professionalOptional.get();
            String oldFileName = professional.getBusinessImagePath();

            professional.setBusinessImagePath(imagePath);
            this.professionalRepository.save(professional);

            if (oldFileName != null && !oldFileName.isEmpty() && !oldFileName.equals("default.png")) {
                fileStorageService.deleteFile(oldFileName);
            }

            return true;
        }
        return false;
    }

    @Override
    public String getBusinessImagePath(Long professionalId) {
        return this.professionalRepository.findById(professionalId)
                .map(ProfessionalEntity::getBusinessImagePath)
                .orElse(null);
    }

    @Override
    public ApiResponse<Long> findIdByBusinessName(String businessName) {
        ProfessionalEntity professional = this.professionalRepository.findByBusinessName(businessName);
        ApiResponse<Long> response = new ApiResponse<>(professional.getId(), "Usuario cargado correctamente", HttpStatus.OK.value());
        return response;
    }

    @Override
    public void professionalStatusChange(Long professionalId, Boolean status) {
        ProfessionalEntity professionalEntity = this.professionalRepository.findById(professionalId).orElse(null);
        professionalEntity.setActive(status);
        this.professionalRepository.save(professionalEntity);
    }

    @Override
    public ApiResponse<List<ProfessionalResponse>> getAllProfessionalsWithFilters(String category, String province, String experience, String minRating, String username) {
        List<ProfessionalResponse> professionalResponses = this.professionalRepository.findAll().stream()
                .filter(professional -> {
                    if (province != null && !province.isEmpty()) {
                        if (professional.getBusinessLocations().isEmpty()
                                || professional.getBusinessLocations().stream()
                                        .noneMatch(loc -> province.equalsIgnoreCase(loc.getProvince()))) {
                            return false;
                        }
                    }

                    if (username != null && !username.isEmpty()) {
                        if (professional.getUser() == null
                                || username.equals(professional.getUser().getUsername())) {
                            return false;
                        }
                    }

                    if (category != null && !category.isEmpty()) {
                        if (professional.getGuild() == null
                                || !category.equalsIgnoreCase(professional.getGuild().getName())) {
                            return false;
                        }
                    }

                    if (experience != null && !experience.isEmpty()) {
                        Integer experienceValue = professional.getExperience();
                        int exp = experienceValue != null ? experienceValue : 0;
                        switch (experience) {
                            case "0-1" -> {
                                if (exp > 1) {
                                    return false;

                                }
                            }
                            case "1-2" -> {
                                if (exp < 1 || exp > 2) {
                                    return false;

                                }
                            }
                            case "2-3" -> {
                                if (exp < 2 || exp > 3) {
                                    return false;

                                }
                            }
                            case "3-4" -> {
                                if (exp < 3 || exp > 4) {
                                    return false;

                                }
                            }
                            case "4-5" -> {
                                if (exp < 4 || exp > 5) {
                                    return false;

                                }
                            }
                            case "5+" -> {
                                if (exp < 5) {
                                    return false;

                                }
                            }
                        }
                    }

                    if (minRating != null && !minRating.isEmpty()) {
                        double rating = professional.getRatings().stream()
                                .mapToDouble(RatingEntity::getScore)
                                .average()
                                .orElse(0.0);

                        if (rating < Double.parseDouble(minRating)) {
                            return false;
                        }
                    }

                    return professional.getActive();
                })
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        ApiResponse<List<ProfessionalResponse>> response = new ApiResponse<>(professionalResponses, "Profesionales cargados correctamente", HttpStatus.OK.value());
        return response;
    }

    @Override
    public ApiResponse<ProfessionalDetailsResponse> getProfessionalDetails(String professionalId) {
        ProfessionalEntity professional = this.professionalRepository.findById(Long.valueOf(professionalId))
                .orElse(null);
                System.out.print(Long.valueOf(professionalId));
        ProfessionalDetailsResponse professionalDetailsResponse = new ProfessionalDetailsResponse();

        if (professional == null) {
            return null;
        }

        professionalDetailsResponse.setId(professional.getId());
        professionalDetailsResponse.setBusinessName(professional.getBusinessName());
        professionalDetailsResponse.setGuild(professional.getGuild().getName());
        professionalDetailsResponse.setExperience(professional.getExperience());
        professionalDetailsResponse.setDescription(professional.getDescription());
        professionalDetailsResponse.setAverageRating(
                professional.getRatings().stream()
                        .mapToDouble(rating -> rating.getScore())
                        .average()
                        .orElse(0.0)
        );
        professionalDetailsResponse.setRatingCount(professional.getRatings().size());
        professionalDetailsResponse.setEmail(professional.getEmail());
        professionalDetailsResponse.setActive(professional.getActive());
        professionalDetailsResponse.setBusinessImagePath(professional.getBusinessImagePath());

        ApiResponse<ProfessionalDetailsResponse> response = new ApiResponse<>(professionalDetailsResponse, "Detalles de profesional cargados correctamente", HttpStatus.OK.value());

        return response;
    }

    private ProfessionalResponse convertToResponse(ProfessionalEntity entity) {
        ProfessionalResponse response = new ProfessionalResponse();
        response.setId(entity.getId());
        response.setBusinessName(entity.getBusinessName());
        response.setGuild(entity.getGuild().getName());
        response.setExperience(entity.getExperience());
        response.setDescription(entity.getDescription());

        double averageRating = entity.getRatings().stream()
                .mapToDouble(rating -> rating.getScore())
                .average()
                .orElse(0.0);
        response.setRating(averageRating);

        if (!entity.getBusinessLocations().isEmpty()) {
            response.setProvince(entity.getBusinessLocations().get(0).getProvince());
        }

        response.setBusinessImagePath(entity.getBusinessImagePath());

        return response;
    }

    @Override
    @Transactional
    public ApiResponse<ProfessionalEntity> create(ProfessionalRequest request) {
        UserEntity user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        GuildEntity guild = guildRepository.findByName(request.getGuild())
                .orElseThrow(() -> new RuntimeException("Guild not found"));

        ProfessionalEntity professional = new ProfessionalEntity();
        professional.setUser(user);
        professional.setGuild(guild);
        professional.setBusinessName(request.getBusinessName());
        professional.setExperience(request.getExperience());
        professional.setDescription(request.getDescription());
        professional.setActive(true);
        professional.setEmail(request.getEmail());

        if (request.getBusinessImagePath() != null) {
            professional.setBusinessImagePath(request.getBusinessImagePath());
        }

        ProfessionalEntity savedProfessional = professionalRepository.save(professional);

        ProfessionalLocationEntity location = new ProfessionalLocationEntity();
        location.setProfessional(savedProfessional);
        location.setAddress(request.getAddress());
        location.setCity(request.getCity());
        location.setProvince(request.getProvince());
        location.setPostalCode(request.getPostalCode());
        location.setCountry(request.getCountry());
        location.setIsPrimary(request.getIsPrimary());
        location.setLandlinePhone(request.getLandlinePhone());
        location.setMobilePhone(request.getMobilePhone());
        location.setBusinessHours(request.getBusinessHours());

        locationRepository.save(location);

        ApiResponse<ProfessionalEntity> response = new ApiResponse<>(professional, "Profesional creado correctamente", HttpStatus.OK.value());

        return response;
    }

    @Override
    @Transactional
    public ApiResponse<ProfessionalEntity> createWithImage(String professionalDataStr, MultipartFile businessImage) {
        ApiResponse<ProfessionalEntity> response;
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            ProfessionalRequest request = objectMapper.readValue(professionalDataStr, ProfessionalRequest.class);

            if (businessImage != null && !businessImage.isEmpty()) {
                String filePath = fileStorageService.storeFile(businessImage);
                request.setBusinessImagePath(filePath);
            }

            UserEntity user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

            GuildEntity guild = guildRepository.findByName(request.getGuild())
                    .orElseThrow(() -> new RuntimeException("Guild not found"));

            ProfessionalEntity professional = new ProfessionalEntity();
            professional.setUser(user);
            professional.setGuild(guild);
            professional.setBusinessName(request.getBusinessName());
            professional.setExperience(request.getExperience());
            professional.setDescription(request.getDescription());
            professional.setActive(true);
            professional.setEmail(request.getEmail());

            if (request.getBusinessImagePath() != null) {
                professional.setBusinessImagePath(request.getBusinessImagePath());
            }

            ProfessionalEntity savedProfessional = professionalRepository.save(professional);

            ProfessionalLocationEntity location = new ProfessionalLocationEntity();
            location.setProfessional(savedProfessional);
            location.setAddress(request.getAddress());
            location.setCity(request.getCity());
            location.setProvince(request.getProvince());
            location.setPostalCode(request.getPostalCode());
            location.setCountry(request.getCountry());
            location.setIsPrimary(request.getIsPrimary());
            location.setLandlinePhone(request.getLandlinePhone());
            location.setMobilePhone(request.getMobilePhone());
            location.setBusinessHours(request.getBusinessHours());

            locationRepository.save(location);

            response = new ApiResponse<>(professional, "Profesional creado correctamente", HttpStatus.OK.value());
        } catch (Exception e) {
            response = new ApiResponse<>(null, "Error al crear professional", HttpStatus.OK.value());
        }

        return response;
    }

    @Override
    @Transactional
    public void update(UpdateProfessionalRequest request) {
        ProfessionalEntity professionalEntity = this.professionalRepository.findById(request.getProfessionalId()).orElse(null);
        GuildEntity guildEntity = this.guildRepository.findByName(request.getGuildName()).orElse(null);

        professionalEntity.setBusinessName(request.getBusinessName());
        professionalEntity.setEmail(request.getEmail());
        professionalEntity.setDescription(request.getDescription());
        professionalEntity.setExperience(request.getExperience());
        professionalEntity.setGuild(guildEntity);

        this.professionalRepository.save(professionalEntity);
    }

    @Override
    public boolean businessNameExists(String businessName) {
        return professionalRepository.existsByBusinessName(businessName);
    }

    @Override
    public boolean emailExists(String email) {
        return professionalRepository.existsByEmail(email);
    }

    @Override
    public void deleteProfessional(Long professionalId) {
        ProfessionalEntity professionalEntity = this.professionalRepository.findById(professionalId).orElse(null);
        this.fileStorageService.deleteFile(professionalEntity.getBusinessImagePath());
        professionalRepository.deleteById(professionalId);
    }
}
