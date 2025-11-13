package br.fiap.ExercicioGS.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.web.service.annotation.GetExchange;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VendaCreateDTO {

    @NotNull
    private Long clienteId;

    @NotNull
    private Long produtoId;

    @NotNull @Min(1)
    private Integer quantidade;


}
