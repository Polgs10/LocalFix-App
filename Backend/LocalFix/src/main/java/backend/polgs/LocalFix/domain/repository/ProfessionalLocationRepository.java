package backend.polgs.LocalFix.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.polgs.LocalFix.domain.entity.ProfessionalLocationEntity;

@Repository
public interface  ProfessionalLocationRepository extends JpaRepository<ProfessionalLocationEntity, Long> {

    List<ProfessionalLocationEntity> findByProfessional_Id(Long professionalId);

}
