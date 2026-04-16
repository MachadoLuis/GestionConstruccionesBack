package compose.project.gestionconstruccionesapi.service.impl;

import compose.project.gestionconstruccionesapi.model.dtos.TowersResponse;
import compose.project.gestionconstruccionesapi.repository.TowersRepository;
import compose.project.gestionconstruccionesapi.service.TowersService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TowersServiceImpl implements TowersService {

    private final TowersRepository towersRepository;
    @Override
    public List<TowersResponse> findAllTowersInProject(Long idProject) {
        return towersRepository.findAllByProjectIdProject(idProject)
                .stream()
                .map(tower -> TowersResponse.builder()
                        .idTower(tower.getIdTower())
                        .towerNumber(tower.getTowerNumber())
                        .build()
                ).toList();
    }
}
