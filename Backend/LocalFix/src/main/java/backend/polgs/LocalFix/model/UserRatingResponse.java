package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRatingResponse {
    private String businessName;
    private Integer score;
    private String comment;
    private String date;
}
