package br.edu.ifsul.cstsi.tds_elena.jogo;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import java.util.List;
import java.util.Optional;


@RepositoryRestResource(exported = false) //Esta anotação desliga a geração automática de controller pelo Spring Rest
public interface JogoRepository extends JpaRepository<Jogo, Long> {
    Optional<List<Jogo>> findByTitulo(String titulo);
}
