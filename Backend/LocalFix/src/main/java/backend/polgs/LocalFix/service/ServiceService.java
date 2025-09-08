package backend.polgs.LocalFix.service;

import java.util.List;

import backend.polgs.LocalFix.domain.entity.ServiceEntity;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.ProfessionalServiceResponse;
import backend.polgs.LocalFix.model.ServiceRequest;

public interface ServiceService {

    List<ServiceEntity> getAllServices();

    ApiResponse<List<ProfessionalServiceResponse>> getAllServicesByProfessionalById(String professionalId);

    void create(ServiceRequest request);

    void update(Long serviceId, ServiceRequest request);

    void delete(Long serviceId);

    // ServiceEntity saveService(ServiceEntity service);
    // ServiceEntity updateService(ServiceEntity service);
    // void deleteService(Long id);
}
