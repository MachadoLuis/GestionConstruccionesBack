package compose.project.gestionconstruccionesapi.repository;

import compose.project.gestionconstruccionesapi.model.entities.Towers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TowersRepository extends JpaRepository<Towers, Long> {
    List<Towers> findAllByProjectIdProject (Long idProject);
}
