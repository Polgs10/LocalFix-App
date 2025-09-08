package backend.polgs.LocalFix.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class AuthResponse {
    private String accessToken;
    private Long id;
    private String username;
    private String email;
}
