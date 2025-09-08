package backend.polgs.LocalFix.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.polgs.LocalFix.domain.entity.ServiceEntity;

@Repository
public interface ServiceRepository extends JpaRepository<ServiceEntity, Long> {
   
    List<ServiceEntity> findByProfessional_Id(Long professionalId);

}
