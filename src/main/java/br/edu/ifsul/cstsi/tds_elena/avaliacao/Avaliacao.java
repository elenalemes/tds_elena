package br.edu.ifsul.cstsi.tds_elena.avaliacao;

import br.edu.ifsul.cstsi.tds_elena.jogo.Jogo;
import br.edu.ifsul.cstsi.tds_elena.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Getter;

import java.time.LocalDate;

//cada user só pode avaliar um jogo uma unica vez. quando ele quiser mudar a avaliação, vamos sobrepor a linha no banco
@Entity
@Table(name = "avaliacoes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Avaliacao {

    @EmbeddedId
    private AvaliacaoId id;

    @Column(nullable = false)
    private int nota;
    private LocalDate data_avaliacao;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @MapsId("jogoId")
    @JoinColumn(name = "jogo_id")
    private Jogo jogo;

    // cada avaliação pertence a um único user e a um único jogo

}
