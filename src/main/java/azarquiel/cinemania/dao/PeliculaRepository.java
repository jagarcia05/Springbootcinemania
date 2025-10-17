package azarquiel.cinemania.dao;

import azarquiel.cinemania.dto.PeliculaDto;

import azarquiel.cinemania.entidades.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaRepository extends JpaRepository<Pelicula, String> {



}
