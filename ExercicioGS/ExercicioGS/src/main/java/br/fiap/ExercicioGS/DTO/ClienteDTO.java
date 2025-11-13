package br.fiap.ExercicioGS.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ClienteDTO {

    @NotBlank
    private String nome;

    @NotBlank @Email
    private String email;

    private String telefone;
}
