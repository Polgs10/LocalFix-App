package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RatingRequest {
    private Long userId;
    private Long professionalId;
    private Integer score;
    private String comment;
}
