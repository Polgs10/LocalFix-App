package backend.polgs.LocalFix.service;

import java.util.List;

import backend.polgs.LocalFix.domain.entity.RatingEntity;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.ProfessionalRatingResponse;
import backend.polgs.LocalFix.model.RatingRequest;
import backend.polgs.LocalFix.model.UserRatingResponse;

public interface RatingService {

    ApiResponse<List<ProfessionalRatingResponse>> getAllRatingsByProfessionalById(String professionalId);

    List<UserRatingResponse> getAllRatingsByUserId(Long userId);

    RatingEntity create(RatingRequest ratingRequest);
}
