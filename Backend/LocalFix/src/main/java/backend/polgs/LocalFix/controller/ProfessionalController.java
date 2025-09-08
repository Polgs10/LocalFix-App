package backend.polgs.LocalFix.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import backend.polgs.LocalFix.config.FileStorageService;
import backend.polgs.LocalFix.domain.entity.ProfessionalEntity;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.ProfessionalDetailsResponse;
import backend.polgs.LocalFix.model.ProfessionalRequest;
import backend.polgs.LocalFix.model.ProfessionalResponse;
import backend.polgs.LocalFix.model.UpdateProfessionalRequest;
import backend.polgs.LocalFix.service.ProfessionalService;

@RestController
@RequestMapping("/api/professionals")
@Controller
@CrossOrigin(origins = "http://localhost:4200")
public class ProfessionalController {

    private final ProfessionalService professionalService;
    @Autowired
    private final FileStorageService fileStorageService;

    public ProfessionalController(ProfessionalService professionalService, FileStorageService fileStorageService) {
        this.professionalService = professionalService;
        this.fileStorageService = fileStorageService;
    }

    @PostMapping(value = "/register-with-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<ProfessionalEntity>> registerWithImage(
            @RequestPart("professionalData") String professionalDataStr,
            @RequestPart("businessImage") MultipartFile businessImage) {

        return ResponseEntity.status(HttpStatus.CREATED).body(this.professionalService.createWithImage(professionalDataStr, businessImage));
    }

    @PutMapping(value = "/{professionalId}/update-business-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Boolean> updateBusinessImage(
            @PathVariable Long professionalId,
            @RequestPart("businessImage") MultipartFile businessImage) {

        try {
            String fileName = fileStorageService.storeFile(businessImage);
            return ResponseEntity.ok(this.professionalService.updateBusinessImage(professionalId, fileName));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(false);
        }
    }

    @GetMapping("/{professionalId}/business-image")
    public ResponseEntity<String> getBusinessImage(@PathVariable Long professionalId) {
        String imagePath = professionalService.getBusinessImagePath(professionalId);
        if (imagePath != null && !imagePath.isEmpty()) {
            return ResponseEntity.ok(imagePath);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ProfessionalResponse>>> getProfessionals(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String province,
            @RequestParam(required = false) String experience,
            @RequestParam(required = false) String minRating,
            @RequestParam(required = false) String username
    ) {
        return ResponseEntity.ok(this.professionalService.getAllProfessionalsWithFilters(category, province, experience, minRating, username));
    }

    @GetMapping("/details/{identifier}")
    public ResponseEntity<ApiResponse<ProfessionalDetailsResponse>> getProfessionalDetails(@PathVariable String identifier) {
        return ResponseEntity.ok(this.professionalService.getProfessionalDetails(identifier));
    }

    @GetMapping("/id/{businessName}")
    public ResponseEntity<ApiResponse<Long>> getProfessionalId(@PathVariable String businessName) {
        return ResponseEntity.ok(professionalService.findIdByBusinessName(businessName));
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<ProfessionalEntity>> registerProfessional(@RequestBody ProfessionalRequest request) {
        return ResponseEntity.ok(professionalService.create(request));
    }

    @PutMapping("/{professionalId}/status")
    public void putMethodName(@PathVariable Long professionalId, @RequestBody Boolean status) {
        this.professionalService.professionalStatusChange(professionalId, status);
    }

    @PutMapping("/update")
    public void update(@RequestBody UpdateProfessionalRequest request) {
        this.professionalService.update(request);
    }

    @GetMapping("/check-business-name/{businessName}")
    public ResponseEntity<Boolean> businessNameExists(@PathVariable String businessName) {
        return ResponseEntity.ok(professionalService.businessNameExists(businessName));
    }

    @GetMapping("/check-email/{email}")
    public ResponseEntity<Boolean> emailExists(@PathVariable String email) {
        return ResponseEntity.ok(professionalService.emailExists(email));
    }

    @DeleteMapping("/{professionalId}")
    public ResponseEntity<Void> deleteProfessional(@PathVariable Long professionalId) {
        professionalService.deleteProfessional(professionalId);
        return ResponseEntity.noContent().build();
    }
}
