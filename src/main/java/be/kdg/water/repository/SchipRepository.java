package be.kdg.water.repository;

import be.kdg.water.domain.Schip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface SchipRepository extends JpaRepository<Schip, UUID> {

@Query("""
    select s
    from Schip s
    left join s.laadkade l on l.id = s.laadkade.id
    left join l.dockoperaties d on d.schipNr = s.schipNr
    left join d.inspectieoperatie i on i.schipNr = s.schipNr
    left join d.bunkeroperatie b on b.schipNr = s.schipNr
    where s.schipNr = :schipNr
""")
Optional<Schip> findSchipOperationsBySchipNr(long schipNr);


    Optional<Schip> findSchipBySchipNr(long schipNr);
}
