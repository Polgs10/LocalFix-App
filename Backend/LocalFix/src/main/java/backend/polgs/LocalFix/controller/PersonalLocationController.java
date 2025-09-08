package backend.polgs.LocalFix.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.polgs.LocalFix.model.PersonalLocationResponse;
import backend.polgs.LocalFix.service.PersonalLocationService;


@RestController
@RequestMapping("/api/personal-locations")
@Controller
@CrossOrigin(origins = "http://localhost:4200")
public class PersonalLocationController {

    private final PersonalLocationService personalLocationService;
    
    public PersonalLocationController(PersonalLocationService personalLocationService) {
        this.personalLocationService = personalLocationService;
    }

    @GetMapping("/location/{userId}")
    public ResponseEntity<PersonalLocationResponse> getPersonalLocationByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(this.personalLocationService.getPersonalLocationByUserId(userId));
    }
    

}
