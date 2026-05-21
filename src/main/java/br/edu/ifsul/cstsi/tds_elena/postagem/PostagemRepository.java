package br.edu.ifsul.cstsi.tds_elena.postagem;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;
import java.util.Optional;

@RepositoryRestResource(exported = false)
public interface PostagemRepository extends JpaRepository<Postagem, Long> {
    Optional<List<Postagem>> findByTitulo(String titulo);
    //List<Postagem> findByTitulo(String titulo);
}
