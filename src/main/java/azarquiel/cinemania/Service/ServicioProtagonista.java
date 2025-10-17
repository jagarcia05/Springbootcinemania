package azarquiel.cinemania.Service;

import azarquiel.cinemania.dto.ProtagonistaDto;
import azarquiel.cinemania.entidades.Protagonista;

import java.util.List;

public interface ServicioProtagonista {

    public List <ProtagonistaDto> getProtagonistas();
    public ProtagonistaDto getProtagonistaId(String id);
    public void addProtagonista(ProtagonistaDto protagonistaDto);
    public void deleteProtagonista(String id);
    public void updateProtagonista(ProtagonistaDto protagonistaDto);
}
