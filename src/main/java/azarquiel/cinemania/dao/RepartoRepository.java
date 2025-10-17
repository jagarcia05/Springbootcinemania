package azarquiel.cinemania.dao;

import azarquiel.cinemania.entidades.RepartoId;
import org.springframework.data.jpa.repository.JpaRepository;
import azarquiel.cinemania.entidades.Reparto;

public interface RepartoRepository extends JpaRepository<Reparto, RepartoId> {
}
