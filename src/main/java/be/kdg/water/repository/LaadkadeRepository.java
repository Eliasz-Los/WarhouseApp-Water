package be.kdg.water.repository;

import be.kdg.water.domain.Laadkade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface LaadkadeRepository extends JpaRepository<Laadkade, UUID> {
    Optional<Laadkade> findLaadkadeByLocatieIgnoreCase(String locatie);
}
