package be.kdg.water.repository;

import be.kdg.water.domain.Inspectieoperatie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InspectieoperatieRepository extends JpaRepository<Inspectieoperatie, UUID> {
    List<Inspectieoperatie> findByGoedgekeurdFalse();
}
