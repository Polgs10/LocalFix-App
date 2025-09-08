package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfessionalRequest {
    private String username;
    private String guild;
    private String businessName;
    private Integer experience;
    private String description;
    private String email;
    private String landlinePhone;
    private String mobilePhone;
    private String address;
    private String city;
    private String postalCode;
    private String province;
    private String country;
    private String businessHours;
    private Boolean isPrimary = true;
    private String businessImagePath;
}
