package backend.polgs.LocalFix.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import backend.polgs.LocalFix.domain.entity.ProfessionalEntity;
import backend.polgs.LocalFix.domain.entity.ProfessionalLocationEntity;
import backend.polgs.LocalFix.domain.repository.ProfessionalLocationRepository;
import backend.polgs.LocalFix.domain.repository.ProfessionalRepository;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.ProfessionalLocationRequest;
import backend.polgs.LocalFix.model.ProfessionalLocationResponse;
import backend.polgs.LocalFix.service.ProfessionalLocationService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfessionalLocationServiceImpl implements ProfessionalLocationService {

    private final ProfessionalLocationRepository professionalLocationRepository;
    private final ProfessionalRepository professionalRepository;

    @Override
    public ApiResponse<List<String>> getAllProfessionalLocations() {
        List<String> provincesNames = this.professionalLocationRepository.findAll().stream()
                .filter(professionalLocation -> professionalLocation.getIsPrimary())
                .map(professionalLocation -> professionalLocation.getProvince())
                .distinct()
                .toList();
        ApiResponse<List<String>> response = new ApiResponse<>(provincesNames, "Provincias cargadas correctamente", HttpStatus.OK.value());

        return response;
    }

    @Override
    public ApiResponse<List<ProfessionalLocationResponse>> getAllLocationsByProfessionalById(String professionalId) {
        List<ProfessionalLocationEntity> locations = professionalLocationRepository.findByProfessional_Id(Long.valueOf(professionalId));
        List<ProfessionalLocationResponse> responses = new ArrayList<>();

        for (ProfessionalLocationEntity location : locations) {
            ProfessionalLocationResponse response = new ProfessionalLocationResponse();

            response.setId(location.getId());
            response.setAddress(location.getAddress());
            response.setCity(location.getCity());
            response.setProvince(location.getProvince());
            response.setPostalCode(location.getPostalCode());
            response.setCountry(location.getCountry());
            response.setLandlinePhone(location.getLandlinePhone());
            response.setMobilePhone(location.getMobilePhone());
            response.setBusinessHours(location.getBusinessHours());
            response.setPrimary(location.getIsPrimary());

            responses.add(response);
        }
        ApiResponse<List<ProfessionalLocationResponse>> response = new ApiResponse<>(responses, "Ubicaciones del usuario cargadas correctamente", HttpStatus.OK.value());

        return response;
    }

    @Override
    public void changePrimaryLocation(Long professionalId, Long locationId) {
        List<ProfessionalLocationEntity> listProfessionalLocationEntity = this.professionalLocationRepository.findByProfessional_Id(professionalId);

        for (ProfessionalLocationEntity professionalLocationEntity : listProfessionalLocationEntity) {
            if (professionalLocationEntity.getId().equals(locationId)) {
                professionalLocationEntity.setIsPrimary(true);
            } else {
                professionalLocationEntity.setIsPrimary(false);
            }
        }

        professionalLocationRepository.saveAll(listProfessionalLocationEntity);
    }

    @Override
    public void create(Long professionalId, ProfessionalLocationRequest request) {
        ProfessionalLocationEntity professionalLocationEntity = new ProfessionalLocationEntity();
        ProfessionalEntity professionalEntity = this.professionalRepository.findById(professionalId).orElse(null);

        professionalLocationEntity.setAddress(request.getAddress());
        professionalLocationEntity.setCity(request.getCity());
        professionalLocationEntity.setProvince(request.getProvince());
        professionalLocationEntity.setPostalCode(request.getPostalCode());
        professionalLocationEntity.setCountry(request.getCountry());
        professionalLocationEntity.setIsPrimary(false);
        professionalLocationEntity.setLandlinePhone(request.getLandlinePhone());
        professionalLocationEntity.setMobilePhone(request.getMobilePhone());
        professionalLocationEntity.setBusinessHours(request.getBusinessHours());
        professionalLocationEntity.setProfessional(professionalEntity);

        this.professionalLocationRepository.save(professionalLocationEntity);
    }

    @Override
    public void update(Long locationId, ProfessionalLocationRequest request) {
        ProfessionalLocationEntity professionalLocationEntity = this.professionalLocationRepository.findById(locationId).orElse(null);

        professionalLocationEntity.setAddress(request.getAddress());
        professionalLocationEntity.setCity(request.getCity());
        professionalLocationEntity.setProvince(request.getProvince());
        professionalLocationEntity.setPostalCode(request.getPostalCode());
        professionalLocationEntity.setCountry(request.getCountry());
        professionalLocationEntity.setIsPrimary(request.getIsPrimary());
        professionalLocationEntity.setLandlinePhone(request.getLandlinePhone());
        professionalLocationEntity.setMobilePhone(request.getMobilePhone());
        professionalLocationEntity.setBusinessHours(request.getBusinessHours());

        this.professionalLocationRepository.save(professionalLocationEntity);
    }

    @Override
    public void delete(Long locationId) {
        this.professionalLocationRepository.deleteById(locationId);
    }
}
