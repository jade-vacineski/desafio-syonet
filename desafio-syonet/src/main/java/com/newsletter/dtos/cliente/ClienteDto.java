package com.newsletter.dtos.cliente;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ClienteDto {
    
    @NotBlank(message = "Nome deve ser preenchido")
    @Size(max = 255, message = "Nome pode ter no máximo 255 caracteres")
    private String nome;

    @NotBlank(message = "E-mail deve ser preenchido")
    @Size(max = 255, message = "E-mail pode ter no máximo 255 caracteres")
    @Email(message = "E-mail inválido")
    private String email;
    
    @NotNull(message = "Data de nascimento deve ser preenchida")
    @Past(message = "Data de nascimento inválida")
    @JsonFormat(pattern = "MM-dd-yyyy")
    private LocalDate dataNascimento;

}
