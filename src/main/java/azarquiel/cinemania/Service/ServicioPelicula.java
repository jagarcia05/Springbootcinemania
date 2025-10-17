package azarquiel.cinemania.Service;

import azarquiel.cinemania.dto.PeliculaDto;
import azarquiel.cinemania.entidades.Pelicula;
import azarquiel.cinemania.entidades.Protagonista;

import java.util.List;

public interface ServicioPelicula  {

 public List<PeliculaDto> getPeliculas();
 public PeliculaDto getPeliculaId(String id);
 public void addPelicula(PeliculaDto peliculaDto);
 public void deletePelicula(String id);
 public void updatePelicula(PeliculaDto peliculaDto);


}
