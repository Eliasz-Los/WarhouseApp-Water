package be.kdg.water.repository;

import be.kdg.water.domain.Bunkeroperatie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface BunkeroperatieRepository extends JpaRepository<Bunkeroperatie, UUID> {
    long countByTijdStipBetween(LocalDateTime startOfDay, LocalDateTime endOfDay);
    Optional<Bunkeroperatie> findBySchipNr(long schipNr);
}
