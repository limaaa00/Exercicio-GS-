package br.fiap.ExercicioGS.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProdutoDTO {

    @NotBlank
    private String nome;

    @NotNull
    private BigDecimal preco;

    @NotNull @Min(0)
    private Integer estoque;
}
