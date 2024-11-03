package be.kdg.water.repository;

import be.kdg.water.domain.Dockoperatie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface DockoperatieRepository extends JpaRepository<Dockoperatie, UUID> {
    Optional<Dockoperatie> findDockoperatieBySchipNr(long schipNr);
}
