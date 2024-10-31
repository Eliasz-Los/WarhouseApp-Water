package be.kdg.water.service;

import be.kdg.water.domain.Schip;
import be.kdg.water.repository.SchipRepository;
import org.springframework.stereotype.Service;

@Service
public class SchipService {
 private final SchipRepository schipRepository;

    public SchipService(SchipRepository schipRepository) {
        this.schipRepository = schipRepository;
    }

  /*  public Schip OverzichtSchip(long schipNr) {
        return schipRepository.findBySchipNr(schipNr);
    }*/
}
