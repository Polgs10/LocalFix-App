package backend.polgs.LocalFix.domain.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "professional_locations")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
public class ProfessionalLocationEntity {
    
    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @ToString.Include
    @JsonIgnore
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professional_id")
    @JsonIgnore
    private ProfessionalEntity professional;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String address;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String city;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String province;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String postalCode;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String country;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private Boolean isPrimary;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String landlinePhone;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String mobilePhone;

    @Column(nullable = false)
    @EqualsAndHashCode.Include
    @ToString.Include
    private String businessHours;
}
