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
        left join Laadkade l on s.laadkade.id = l.id
        left join Dockoperatie d on d.laadkade.id = l.id
        left join Inspectieoperatie i on s.schipNr = i.schipNr
        left join Bunkeroperatie b on s.schipNr = b.schipNr
        where s.schipNr = :schipNr
    """)
    Optional<Schip> findSchipOperationsBySchipNr(long schipNr);
}
