package br.edu.ifsul.cstsi.tds_elena.user;

import br.edu.ifsul.cstsi.tds_elena.avaliacao.Avaliacao;
import br.edu.ifsul.cstsi.tds_elena.jogo.Jogo;
import br.edu.ifsul.cstsi.tds_elena.postagem.Postagem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Getter;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String username;
    private String email;

    //jogos não pertecem a user. user não pertecem a jogos. eles se relacionam atraves de avaliacao
   // @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
   // private List<Jogo> jogos;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Postagem> postagens;
    //um user pode ter várias postagens

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Avaliacao> avaliacoes;
    //um user pode ter várias avaliações

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "favoritos",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "jogo_id")
    )
    private List<Jogo> jogos;

}
