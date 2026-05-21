package br.edu.ifsul.cstsi.tds_elena.user;

import br.edu.ifsul.cstsi.tds_elena.avaliacao.Avaliacao;
import br.edu.ifsul.cstsi.tds_elena.jogo.Jogo;
import br.edu.ifsul.cstsi.tds_elena.postagem.Postagem;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;
import java.util.Collection;

@Entity(name = "User")
@Table(name = "user")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User implements UserDetails{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private String username;
    @Column(unique = true)
    private String email;
    private String senha;
    private boolean isConfirmado = false;

    //jogos não pertecem a user. user não pertecem a jogos. eles se relacionam atraves de avaliacao
   // @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
   // private List<Jogo> jogos;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_perfis",
            joinColumns = @JoinColumn(name = "user_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "perfis_id", referencedColumnName = "id"))
    private List<Perfil> perfis;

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

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return perfis;
    }

    @Override
    public String getPassword() {
        return senha;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    //Método utilitário para gerar o Hash da senha
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println(encoder.encode("teste12@"));
    }

}
