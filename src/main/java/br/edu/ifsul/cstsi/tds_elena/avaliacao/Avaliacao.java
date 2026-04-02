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
@Table(name = "avaliacoes", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "jogo_id"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Avaliacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int nota;
    private LocalDate data_avaliacao;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "jogo_id")
    private Jogo jogo;

    // cada avaliação pertence a um único user e a um único jogo

}
