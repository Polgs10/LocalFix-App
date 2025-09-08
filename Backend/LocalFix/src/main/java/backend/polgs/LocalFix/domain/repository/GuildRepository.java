package backend.polgs.LocalFix.domain.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import backend.polgs.LocalFix.domain.entity.GuildEntity;

@Repository
public interface GuildRepository extends JpaRepository<GuildEntity, Long> {
    Optional<GuildEntity> findByName(String name);
}
