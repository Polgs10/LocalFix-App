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
import backend.polgs.LocalFix.model.ProfessionalLocationRequest;
import backend.polgs.LocalFix.model.ProfessionalLocationResponse;
import backend.polgs.LocalFix.service.ProfessionalLocationService;

@RestController
@RequestMapping("/api/professional-locations")
@Controller
@CrossOrigin(origins = "http://localhost:4200")
public class ProfessionalLocationController {

    private final ProfessionalLocationService professionalLocationService;

    public ProfessionalLocationController(ProfessionalLocationService professionalLocationService) {
        this.professionalLocationService = professionalLocationService;
    }

    @GetMapping("/locations/{identifier}")
    public ResponseEntity<ApiResponse<List<ProfessionalLocationResponse>>> getProfessionalDetails(@PathVariable String identifier) {
        return ResponseEntity.ok(this.professionalLocationService.getAllLocationsByProfessionalById(identifier));
    }

    @GetMapping("/provinces")
    public ResponseEntity<ApiResponse<List<String>>> getProvinces() {
        return ResponseEntity.ok(this.professionalLocationService.getAllProfessionalLocations());
    }

    @PutMapping("{professionalId}/{locationId}")
    public void changePrimaryLocation(@PathVariable Long professionalId, @PathVariable Long locationId) {
        this.professionalLocationService.changePrimaryLocation(professionalId, locationId);
    }

    @PostMapping("{professionalId}")
    public void create(@PathVariable Long professionalId, @RequestBody ProfessionalLocationRequest request) {
        this.professionalLocationService.create(professionalId, request);
    }

    @PutMapping("{locationId}")
    public void update(@PathVariable Long locationId, @RequestBody ProfessionalLocationRequest request) {
        this.professionalLocationService.update(locationId, request);
    }

    @DeleteMapping("{locationId}")
    public void delete(@PathVariable Long locationId) {
        this.professionalLocationService.delete(locationId);
    }
}
