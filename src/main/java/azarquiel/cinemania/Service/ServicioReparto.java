package azarquiel.cinemania.Service;

import azarquiel.cinemania.dto.RepartoDto;
import azarquiel.cinemania.entidades.Reparto;
import azarquiel.cinemania.entidades.RepartoId;

import java.util.List;

public interface ServicioReparto {
    public List<RepartoDto> getReparto();
    public RepartoDto getRepartoId(RepartoId repartoId);
    public void addReparto(RepartoDto reparto);
    public void deleteReparto(RepartoId repartoId);
    public void updateReparto(RepartoDto reparto);


}
