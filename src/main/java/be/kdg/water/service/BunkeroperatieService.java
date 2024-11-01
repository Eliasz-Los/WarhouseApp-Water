package be.kdg.water.service;

import be.kdg.water.domain.Bunkeroperatie;
import be.kdg.water.domain.util.BunkerStatus;
import be.kdg.water.repository.BunkeroperatieRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class BunkeroperatieService {
    private final BunkeroperatieRepository bunkeroperatieRepository;

    @Value("${water.max-bunker-operaties-per-dag}")
    private int maxBunkerOperatiesPerDag;

    @Value("${water.current-time}")
    private LocalDateTime currentTime;

    public BunkeroperatieService(BunkeroperatieRepository bunkeroperatieRepository) {
        this.bunkeroperatieRepository = bunkeroperatieRepository;
    }

    public Bunkeroperatie addBunkerOperatie(long schipNr, LocalDateTime tijdStip, BunkerStatus status) {
        try {
            Bunkeroperatie bunkeroperatie = new Bunkeroperatie(schipNr, tijdStip, status);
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

}
