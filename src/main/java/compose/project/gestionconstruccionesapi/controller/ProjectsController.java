package compose.project.gestionconstruccionesapi.controller;

import compose.project.gestionconstruccionesapi.model.dtos.ProjectsResponse;
import compose.project.gestionconstruccionesapi.service.impl.ProjectsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectsController {

    private final ProjectsServiceImpl projectsService;

    @GetMapping
    private List<ProjectsResponse> getAllProjects(){
        return projectsService.getAllProjects();
    }
}
