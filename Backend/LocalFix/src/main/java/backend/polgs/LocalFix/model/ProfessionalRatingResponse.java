package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfessionalRatingResponse {
    private String username;
    private String comment;
    private Integer score; 
    private String date; 
    private String profileImagePath;
}
