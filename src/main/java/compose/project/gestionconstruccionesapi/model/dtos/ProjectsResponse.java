package compose.project.gestionconstruccionesapi.model.dtos;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Builder
public class ProjectsResponse {
    private Long idProject;
    private String projectName;
}
