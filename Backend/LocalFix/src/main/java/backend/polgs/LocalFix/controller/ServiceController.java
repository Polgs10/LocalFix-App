package backend.polgs.LocalFix.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import backend.polgs.LocalFix.model.ApiResponse;

import backend.polgs.LocalFix.model.ProfessionalServiceResponse;
import backend.polgs.LocalFix.model.ServiceRequest;
import backend.polgs.LocalFix.service.ServiceService;


@RestController
@RequestMapping("/api/services")
@Controller
@CrossOrigin(origins = "http://localhost:4200")
public class ServiceController {

    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @GetMapping("/services-professional/{identifier}") 
    public ResponseEntity<ApiResponse<List<ProfessionalServiceResponse>>> getProfessionalDetails( @PathVariable String identifier) {
        return ResponseEntity.ok(this.serviceService.getAllServicesByProfessionalById(identifier));
    }

    @PostMapping
    public void create(@RequestBody ServiceRequest request) {
        this.serviceService.create(request);
    }

    @PutMapping("{serviceId}")
    public void update(@PathVariable Long serviceId, @RequestBody ServiceRequest request) {
        this.serviceService.update(serviceId, request);
    }

    @DeleteMapping("{serviceId}")
    public void delete(@PathVariable Long serviceId) {
        this.serviceService.delete(serviceId);
    }
    
}
