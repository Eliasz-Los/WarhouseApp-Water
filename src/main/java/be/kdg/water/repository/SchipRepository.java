package be.kdg.water.repository;

import be.kdg.water.domain.Schip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SchipRepository extends JpaRepository<Schip, UUID> {

    Optional<Schip> findSchipWithAllOperationsBySchipNr(long schipNr);
}
