package compose.project.gestionconstruccionesapi.service;

import compose.project.gestionconstruccionesapi.model.dtos.TowersResponse;

import java.util.List;

public interface TowersService {

    List<TowersResponse> findAllTowersInProject (Long idProject);

}
