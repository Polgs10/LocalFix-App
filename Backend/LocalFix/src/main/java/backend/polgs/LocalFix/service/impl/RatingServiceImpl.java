package backend.polgs.LocalFix.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import backend.polgs.LocalFix.domain.entity.ProfessionalEntity;
import backend.polgs.LocalFix.domain.entity.RatingEntity;
import backend.polgs.LocalFix.domain.entity.UserEntity;
import backend.polgs.LocalFix.domain.repository.ProfessionalRepository;
import backend.polgs.LocalFix.domain.repository.RatingRepository;
import backend.polgs.LocalFix.domain.repository.UserRepository;
import backend.polgs.LocalFix.model.ApiResponse;
import backend.polgs.LocalFix.model.ProfessionalRatingResponse;
import backend.polgs.LocalFix.model.RatingRequest;
import backend.polgs.LocalFix.model.UserRatingResponse;
import backend.polgs.LocalFix.service.RatingService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {

    private final RatingRepository ratingRepository;
    private final UserRepository userRepository;
    private final ProfessionalRepository professionalRepository;

    @Override
    public RatingEntity create(RatingRequest ratingRequest) {
        RatingEntity ratingEntity = new RatingEntity();
        ProfessionalEntity professionalEntity = this.professionalRepository.findById(ratingRequest.getProfessionalId()).orElse(null);
        UserEntity userEntity = this.userRepository.findById(ratingRequest.getUserId()).orElse(null);

        ratingEntity.setUser(userEntity);
        ratingEntity.setProfessional(professionalEntity);
        ratingEntity.setComment(ratingRequest.getComment());
        ratingEntity.setScore(ratingRequest.getScore());

        professionalEntity.getRatings().add(ratingEntity);
        userEntity.getRatings().add(ratingEntity);

        return this.ratingRepository.save(ratingEntity);
    }

    @Override
    public List<UserRatingResponse> getAllRatingsByUserId(Long userId) {
        List<RatingEntity> ratings = this.ratingRepository.findByUser_Id(userId);
        List<UserRatingResponse> responses = new ArrayList<>();

        for (RatingEntity rating : ratings) {
            UserRatingResponse response = new UserRatingResponse();
            
            response.setBusinessName(rating.getProfessional().getBusinessName());
            response.setScore(rating.getScore());
            response.setComment(rating.getComment());
            response.setDate(rating.getDate().toString());

            responses.add(response);
        }

        return responses;
    }

    @Override
    public ApiResponse<List<ProfessionalRatingResponse>> getAllRatingsByProfessionalById(String professionalId) {
        List<RatingEntity> ratings = this.ratingRepository.findByProfessional_Id(Long.valueOf(professionalId));
        List<ProfessionalRatingResponse> responses = new ArrayList<>();
        
        for (RatingEntity rating : ratings) {
            ProfessionalRatingResponse response = new ProfessionalRatingResponse();
            
            response.setUsername(rating.getUser().getUsername());
            response.setScore(rating.getScore());
            response.setComment(rating.getComment());
            response.setDate(rating.getDate().toString());
            response.setProfileImagePath(rating.getUser().getProfileImagePath());

            responses.add(response);
        }
        ApiResponse<List<ProfessionalRatingResponse>> response = new ApiResponse<>(responses, "Categorías cargadas correctamente", HttpStatus.OK.value());

        return response;
    }

}
