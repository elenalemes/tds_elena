package br.edu.ifsul.cstsi.tds_elena.avaliacao;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AvaliacaoId implements Serializable {

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "jogo_id")
    private Long jogoId;

}
