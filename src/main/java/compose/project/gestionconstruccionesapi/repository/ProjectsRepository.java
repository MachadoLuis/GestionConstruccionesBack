package compose.project.gestionconstruccionesapi.repository;

import compose.project.gestionconstruccionesapi.model.dtos.ProjectsResponse;
import compose.project.gestionconstruccionesapi.model.entities.Projects;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface ProjectsRepository extends JpaRepository<Projects, Long> {
    Projects findByIdProject (Long idProject);

}
