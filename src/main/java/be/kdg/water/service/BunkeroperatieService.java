package be.kdg.water.service;

import be.kdg.water.domain.Bunkeroperatie;
import be.kdg.water.domain.util.BunkerStatus;
import be.kdg.water.repository.BunkeroperatieRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class BunkeroperatieService {
    private final BunkeroperatieRepository bunkeroperatieRepository;
    private final DockoperatieService dockoperatieService;

    @Value("${water.max-bunker-operaties-per-dag}")
    private int maxBunkerOperatiesPerDag;

    @Value("${water.current-time}")
    private LocalDateTime currentTime;

    public BunkeroperatieService(BunkeroperatieRepository bunkeroperatieRepository, DockoperatieService dockoperatieService) {
        this.bunkeroperatieRepository = bunkeroperatieRepository;
        this.dockoperatieService = dockoperatieService;
    }

    public Bunkeroperatie addBunkerOperatie(long schipNr, LocalDateTime tijdStip, BunkerStatus status) {
        try {
            Bunkeroperatie bunkeroperatie = new Bunkeroperatie(schipNr, tijdStip, status);
            bunkeroperatieRepository.save(bunkeroperatie);
            dockoperatieService.addBunkeroperatie(bunkeroperatie);
            return bunkeroperatieRepository.save(bunkeroperatie);
        }
        catch (DataIntegrityViolationException ex) {
            throw new RuntimeException("Error saving bunkeroperatie", ex);
        }
    }

    public Boolean canAddBunkerOperatie(){
        LocalDateTime startOfDay = currentTime.toLocalDate().atStartOfDay();
        LocalDateTime endOfDay = currentTime.toLocalDate().atTime(LocalTime.MAX);
        return bunkeroperatieRepository.countByTijdStipBetween(startOfDay,endOfDay) < maxBunkerOperatiesPerDag;
    }

    public Optional<Bunkeroperatie> updateStatus(long schipNr, BunkerStatus status) {
        Optional<Bunkeroperatie> bunkeroperatie = bunkeroperatieRepository.findBySchipNr(schipNr);
        bunkeroperatie.ifPresent(b -> {
            b.setStatus(status);
            bunkeroperatieRepository.save(b);
        });
        return bunkeroperatie;
    }

}
