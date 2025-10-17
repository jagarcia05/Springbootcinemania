package azarquiel.cinemania.dao;

import azarquiel.cinemania.entidades.Protagonista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProtagonistaRepository extends JpaRepository<Protagonista, String> {
}
