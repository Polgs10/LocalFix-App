package backend.polgs.LocalFix.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import backend.polgs.LocalFix.domain.entity.ProfessionalEntity;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.ProfessionalDetailsResponse;
import backend.polgs.LocalFix.model.ProfessionalRequest;
import backend.polgs.LocalFix.model.ProfessionalResponse;
import backend.polgs.LocalFix.model.UpdateProfessionalRequest;

public interface ProfessionalService {

    ApiResponse<List<ProfessionalResponse>> getAllProfessionalsWithFilters(String category, String province, String experience, String minRating, String username);

    ApiResponse<ProfessionalDetailsResponse> getProfessionalDetails(String username);

    ApiResponse<Long> findIdByBusinessName(String businessName);

    ApiResponse<ProfessionalEntity> create(ProfessionalRequest request);

    ApiResponse<ProfessionalEntity> createWithImage(String professionalDataStr, MultipartFile businessImage);

    void update(UpdateProfessionalRequest request);

    void professionalStatusChange(Long professionalId, Boolean status);

    boolean updateBusinessImage(Long professionalId, String imagePath);

    String getBusinessImagePath(Long professionalId);

    boolean businessNameExists(String businessName);

    boolean emailExists(String email);

    void deleteProfessional(Long professionalId);
}
