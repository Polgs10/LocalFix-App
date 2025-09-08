package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProfessionalRequest {
    private Long professionalId;
    private String businessName;
    private String guildName;
    private String email;
    private String description;
    private Integer experience;
}
