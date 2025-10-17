package azarquiel.cinemania.Service;

import azarquiel.cinemania.dao.ProtagonistaRepository;
import azarquiel.cinemania.dto.ProtagonistaDto;
import azarquiel.cinemania.entidades.Protagonista;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServicioProtagonistaimp implements ServicioProtagonista {
    private ProtagonistaRepository protagonistaRepository;
    @Autowired
    public ServicioProtagonistaimp(ProtagonistaRepository protagonistaRepository) {
        this.protagonistaRepository = protagonistaRepository;
    }

    @Override
    public List<ProtagonistaDto> getProtagonistas() {
        List <Protagonista> protagonistas = protagonistaRepository.findAll();
        List <ProtagonistaDto> protagonistaDtos = new ArrayList<>();
        for (Protagonista protagonista : protagonistas) {
            protagonistaDtos.add(new ProtagonistaDto(protagonista.getNombre(), protagonista.getIdprotagonista()));
        }
        return protagonistaDtos;

    }

    @Override
    public ProtagonistaDto getProtagonistaId(String id) {
        Protagonista protagonista = protagonistaRepository.findById(id).get();
        ProtagonistaDto protagonistaDto = new ProtagonistaDto(protagonista.getNombre(), protagonista.getIdprotagonista());
        return protagonistaDto;

    }

    @Override
    public void addProtagonista(ProtagonistaDto protagonistaDto) {
        Protagonista protagonista = new Protagonista(protagonistaDto.getProtagonistaid(), protagonistaDto.getNombre());
        protagonistaRepository.save(protagonista);

    }

    @Override
    public void deleteProtagonista(String id) {
        protagonistaRepository.deleteById(id);

    }

    @Override
    public void updateProtagonista(ProtagonistaDto protagonistaDto) {
        Protagonista protagonista = new Protagonista(protagonistaDto.getProtagonistaid(), protagonistaDto.getNombre());
        protagonistaRepository.save(protagonista);

    }
}
