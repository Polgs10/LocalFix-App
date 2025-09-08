package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfessionalLocationRequest {
    private String address;
    private String city;
    private String province;
    private String postalCode;
    private String country;
    private Boolean isPrimary;
    private String landlinePhone;
    private String mobilePhone;
    private String businessHours;       
}
