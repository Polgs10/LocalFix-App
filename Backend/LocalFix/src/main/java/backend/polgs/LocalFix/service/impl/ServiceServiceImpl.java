package backend.polgs.LocalFix.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import backend.polgs.LocalFix.domain.entity.ProfessionalEntity;
import backend.polgs.LocalFix.domain.entity.ServiceEntity;
import backend.polgs.LocalFix.domain.repository.ProfessionalRepository;
import backend.polgs.LocalFix.domain.repository.ServiceRepository;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.ProfessionalServiceResponse;
import backend.polgs.LocalFix.model.ServiceRequest;
import backend.polgs.LocalFix.service.ServiceService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ServiceServiceImpl implements ServiceService {

    private final ServiceRepository serviceRepository;
    private final ProfessionalRepository professionalRepository;

    @Override
    public List<ServiceEntity> getAllServices() {
        return this.serviceRepository.findAll();
    }

    @Override
    public void create(ServiceRequest request) {
        ServiceEntity serviceEntity = new ServiceEntity();
        ProfessionalEntity professionalEntity = this.professionalRepository.findById(request.getProfessionalId()).orElse(null);

        serviceEntity.setName(request.getName());
        serviceEntity.setDescription(request.getDescription());
        serviceEntity.setPrice(request.getPrice());
        serviceEntity.setEstimatedDuration(request.getEstimatedDuration());
        serviceEntity.setProfessional(professionalEntity);

        this.serviceRepository.save(serviceEntity);
    }

    @Override
    public void update(Long serviceId, ServiceRequest request) {
        ServiceEntity serviceEntity = serviceRepository.findById(serviceId)
                .orElse(null);

        ProfessionalEntity professionalEntity = null;
        if (request.getProfessionalId() != null) {
            professionalEntity = professionalRepository.findById(request.getProfessionalId())
                    .orElse(null);
        }

        serviceEntity.setName(request.getName());
        serviceEntity.setDescription(request.getDescription());
        serviceEntity.setPrice(request.getPrice());
        serviceEntity.setEstimatedDuration(request.getEstimatedDuration());

        if (professionalEntity != null) {
            serviceEntity.setProfessional(professionalEntity);
        }

        serviceRepository.save(serviceEntity);
    }

    @Override
    public ApiResponse<List<ProfessionalServiceResponse>> getAllServicesByProfessionalById(String professionalId) {
        List<ServiceEntity> services = this.serviceRepository.findByProfessional_Id(Long.valueOf(professionalId));
        List<ProfessionalServiceResponse> responses = new ArrayList<>();

        for (ServiceEntity service : services) {
            ProfessionalServiceResponse response = new ProfessionalServiceResponse();

            response.setId(service.getId());
            response.setName(service.getName());
            response.setDescription(service.getDescription());
            response.setPrice(service.getPrice());
            response.setEstimatedDuration(service.getEstimatedDuration());

            responses.add(response);
        }
        ApiResponse<List<ProfessionalServiceResponse>> response = new ApiResponse<>(responses, "Servicios del profesional cargados correctamente", HttpStatus.OK.value());

        return response;
    }

    @Override
    public void delete(Long serviceId) {
        this.serviceRepository.deleteById(serviceId);
    }
}
