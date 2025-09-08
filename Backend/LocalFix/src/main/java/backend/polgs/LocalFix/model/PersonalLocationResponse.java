package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonalLocationResponse {
    private Long id;
    private String address;
    private String city;
    private String province;
    private String postalCode;
    private String country;
}
