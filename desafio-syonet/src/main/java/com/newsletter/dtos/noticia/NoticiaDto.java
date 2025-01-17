package com.newsletter.dtos.noticia;

import org.hibernate.validator.constraints.URL;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
public class NoticiaDto {

    @NotBlank
    @Size(max = 255, message = "O título pode ter no máximo 255 caracteres")
    private String titulo;

    @NotBlank
    @Size(max = 500, message = "A descrição pode ter no máximo 255 caracteres")
    private String descricao;

    @NotBlank
    @Pattern(regexp = "^(https?://)?(www\\.)?[a-zA-Z0-9-]+(\\.[a-zA-Z]{2,6})+(/\\S*)?$", message = "Link inválido")
    private String link;
}
