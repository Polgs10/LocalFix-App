package backend.polgs.LocalFix.service;

import java.util.List;

import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.ProfessionalLocationRequest;
import backend.polgs.LocalFix.model.ProfessionalLocationResponse;

public interface ProfessionalLocationService {

    ApiResponse<List<ProfessionalLocationResponse>> getAllLocationsByProfessionalById(String professionalId);

    ApiResponse<List<String>> getAllProfessionalLocations();

    void changePrimaryLocation(Long professionalId, Long locationId);

    void create(Long professionalId, ProfessionalLocationRequest request);

    void update(Long locationId, ProfessionalLocationRequest request);

    void delete(Long locationId);
}
