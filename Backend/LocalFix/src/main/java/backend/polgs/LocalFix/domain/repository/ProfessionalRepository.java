package backend.polgs.LocalFix.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.polgs.LocalFix.domain.entity.ProfessionalEntity;

@Repository
public interface ProfessionalRepository extends JpaRepository<ProfessionalEntity, Long>{
    ProfessionalEntity findByBusinessName(String businessName);

    boolean existsByBusinessName(String businessName);

    boolean existsByEmail(String email);
}
