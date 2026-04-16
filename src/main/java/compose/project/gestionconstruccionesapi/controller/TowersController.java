package compose.project.gestionconstruccionesapi.controller;

import compose.project.gestionconstruccionesapi.model.dtos.TowersResponse;
import compose.project.gestionconstruccionesapi.service.impl.TowersServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/towers")
@RequiredArgsConstructor
public class TowersController {
    private final TowersServiceImpl towersService;

    @GetMapping("/{idProject}")
    private List<TowersResponse> getAllTowersInProjectById (@PathVariable Long idProject){
        return  towersService.findAllTowersInProject(idProject);
    }
}
