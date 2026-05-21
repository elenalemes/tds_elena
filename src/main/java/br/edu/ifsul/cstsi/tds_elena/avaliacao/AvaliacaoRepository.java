package br.edu.ifsul.cstsi.tds_elena.avaliacao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(exported = false)
public interface AvaliacaoRepository extends JpaRepository<Avaliacao, AvaliacaoId> {

    // Busca todas as avaliações de um usuário específico
    List<Avaliacao> findByIdUserId(Long userId);

    // Busca todas as avaliações de um jogo específico
    List<Avaliacao> findByIdJogoId(Long jogoId);

}