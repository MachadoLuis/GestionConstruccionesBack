package compose.project.gestionconstruccionesapi.service;

import compose.project.gestionconstruccionesapi.model.dtos.ProjectsResponse;

import java.util.List;

public interface ProjectsService {
    List<ProjectsResponse> getAllProjects();
}
