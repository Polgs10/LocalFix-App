package backend.polgs.LocalFix.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import backend.polgs.LocalFix.domain.entity.RatingEntity;
import backend.polgs.LocalFix.model.ProfessionalRatingResponse;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.RatingRequest;
import backend.polgs.LocalFix.model.UserRatingResponse;
import backend.polgs.LocalFix.service.RatingService;

@RestController
@RequestMapping("/api/ratings")
@Controller
@CrossOrigin(origins = "http://localhost:4200")
public class RatingController {

    private final RatingService ratingService;
    
    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @GetMapping("/ratings/{identifier}") 
    public ResponseEntity<ApiResponse<List<ProfessionalRatingResponse>>> getProfessionalDetails( @PathVariable String identifier) {
        return ResponseEntity.ok(this.ratingService.getAllRatingsByProfessionalById(identifier));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserRatingResponse>> getRatingsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(this.ratingService.getAllRatingsByUserId(userId));
    }

    @PostMapping("/new/rating")
    public ResponseEntity<RatingEntity> login(@RequestBody RatingRequest ratingRequest) {
        return ResponseEntity.ok(this.ratingService.create(ratingRequest));
    }
}
