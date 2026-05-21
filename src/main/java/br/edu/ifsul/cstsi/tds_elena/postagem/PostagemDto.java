package br.edu.ifsul.cstsi.tds_elena.postagem;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link Postagem}
 */
public record PostagemDto(Long id, String titulo, String conteudo, LocalDateTime data_publicacao,
                          Long userId) implements Serializable {

    public PostagemDto(Postagem postagem) {
        this(
                postagem.getId(),
                postagem.getTitulo(),
                postagem.getConteudo(),
                postagem.getData_publicacao(),
                postagem.getUser() != null ? postagem.getUser().getId() : null  // evita NullPointerException
        );
    }
}