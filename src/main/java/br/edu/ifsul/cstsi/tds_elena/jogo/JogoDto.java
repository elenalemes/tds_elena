package br.edu.ifsul.cstsi.tds_elena.jogo;

import java.io.Serializable;

/**
 * DTO for {@link Jogo}
 */
public record JogoDto(Long id, String titulo, String descricao, String jogo, String imagem) implements Serializable {

  public JogoDto(Jogo jogo){
    this(jogo.getId(), jogo.getTitulo(), jogo.getDescricao(), jogo.getJogo(), jogo.getImagem());
  }

}