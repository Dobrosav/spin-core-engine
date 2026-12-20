package io.github.dobrosav.spincoreengine.db.repository;

import io.github.dobrosav.spincoreengine.db.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Long> {
}
