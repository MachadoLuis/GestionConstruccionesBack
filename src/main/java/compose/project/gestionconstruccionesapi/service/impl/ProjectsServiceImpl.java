package compose.project.gestionconstruccionesapi.service.impl;

import compose.project.gestionconstruccionesapi.model.dtos.ProjectsResponse;
import compose.project.gestionconstruccionesapi.model.entities.Projects;
import compose.project.gestionconstruccionesapi.repository.ProjectsRepository;
import compose.project.gestionconstruccionesapi.service.ProjectsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectsServiceImpl implements ProjectsService  {
    private final ProjectsRepository projectsRepository;
    @Override
    public List<ProjectsResponse> getAllProjects() {
        List<Projects> projects= projectsRepository.findAll();

        return projects.stream()
            .map(project -> ProjectsResponse.builder()
                .idProject(project.getIdProject())
                .projectName(project.getProjectName())
                .build()
            ).toList();
    }

}
