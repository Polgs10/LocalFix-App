package backend.polgs.LocalFix.domain.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.polgs.LocalFix.domain.entity.PersonalLocationEntity;

@Repository
public interface PersonalLocationRepository extends JpaRepository<PersonalLocationEntity, Long> {
    Optional<PersonalLocationEntity> findByUserId(Long userId);
}
