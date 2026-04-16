package compose.project.gestionconstruccionesapi.model.dtos;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TowersResponse {

    private Long idTower;
    private Integer towerNumber;

}
