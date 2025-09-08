package backend.polgs.LocalFix.domain.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.polgs.LocalFix.domain.entity.RatingEntity;

@Repository
public interface RatingRepository extends JpaRepository<RatingEntity, Long> {
    List<RatingEntity> findByProfessional_Id(Long professionalId);
    List<RatingEntity> findByUser_Id(Long userId);
}
