package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfessionalServiceResponse {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer estimatedDuration;
}
