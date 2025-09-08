package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfessionalDetailsResponse {
    private Long id;
    private String businessName;
    private String guild;
    private Integer experience;
    private String description;
    private Double averageRating;
    private Integer ratingCount;
    private String businessImagePath;
    private Boolean active;
    private String email;
}
