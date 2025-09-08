package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfessionalResponse {
    private Long id;
    private String businessName;
    private String guild;
    private Integer experience;
    private String description;
    private Double rating;
    private String province;
    private String businessImagePath;
}
