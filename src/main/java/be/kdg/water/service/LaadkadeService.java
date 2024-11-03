package be.kdg.water.service;

import be.kdg.water.domain.Laadkade;
import be.kdg.water.repository.LaadkadeRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LaadkadeService {
    private final LaadkadeRepository laadkadeRepository;

    public LaadkadeService(LaadkadeRepository laadkadeRepository) {
        this.laadkadeRepository = laadkadeRepository;
    }

    public Optional<Laadkade> findLaadkadeByLocatie(String locatie) {
        return laadkadeRepository.findLaadkadeByLocatieIgnoreCase(locatie);
    }

    public void saveLaadkade(Laadkade laadkade){
        laadkadeRepository.save(laadkade);
    }
}
