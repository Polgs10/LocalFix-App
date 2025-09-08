package backend.polgs.LocalFix.domain.entity;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class UserEntity {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @ToString.Include
    private Long id;

    @Column(nullable = false, unique = true)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String username;

    @Column(name = "profile_image_path")
    private String profileImagePath;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String name;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String firstName;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String lastName;

    @Column(nullable = false, unique = true)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String email;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String phone;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String password;

    @Column(name = "date_registration", nullable = false)
    private OffsetDateTime dateRegistration = OffsetDateTime.now();

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference(value = "user-professional")
    private ProfessionalEntity professional;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private PersonalLocationEntity location;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<RatingEntity> ratings = new ArrayList<>();
}