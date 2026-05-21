package br.edu.ifsul.cstsi.tds_elena.avaliacao;

import br.edu.ifsul.cstsi.tds_elena.jogo.Jogo;
import br.edu.ifsul.cstsi.tds_elena.jogo.JogoRepository;
import br.edu.ifsul.cstsi.tds_elena.user.User;
import br.edu.ifsul.cstsi.tds_elena.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/avaliacoes")
public class AvaliacaoController {

    private final AvaliacaoRepository avaliacaoRepository;
    private final UserRepository userRepository;
    private final JogoRepository jogoRepository;

    public AvaliacaoController(AvaliacaoRepository avaliacaoRepository,
                               UserRepository userRepository,
                               JogoRepository jogoRepository) {
        this.avaliacaoRepository = avaliacaoRepository;
        this.userRepository = userRepository;
        this.jogoRepository = jogoRepository;
    }

    // -----------------------------------------------------------------------
    // GET /api/v1/avaliacoes
    // Retorna todas as avaliações
    // -----------------------------------------------------------------------

    @GetMapping
    public ResponseEntity<List<AvaliacaoDto>> findAll() {
        List<AvaliacaoDto> avaliacoes = avaliacaoRepository.findAll()
                .stream()
                .map(AvaliacaoDto::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok(avaliacoes);
    }

    // -----------------------------------------------------------------------
    // GET /api/v1/avaliacoes/{userId}/{jogoId}
    // Retorna uma avaliação específica pela chave composta
    // -----------------------------------------------------------------------

    @GetMapping("/{userId}/{jogoId}")
    public ResponseEntity<AvaliacaoDto> findById(@PathVariable Long userId,
                                                 @PathVariable Long jogoId) {
        AvaliacaoId id = new AvaliacaoId(userId, jogoId);
        Optional<Avaliacao> avaliacao = avaliacaoRepository.findById(id);
        return avaliacao
                .map(a -> ResponseEntity.ok(new AvaliacaoDto(a)))
                .orElse(ResponseEntity.notFound().build());
    }

    // -----------------------------------------------------------------------
    // POST /api/v1/avaliacoes
    // Cria uma nova avaliação (ou sobrepõe se já existir — upsert pelo JPA)
    // -----------------------------------------------------------------------

    @PostMapping
    public ResponseEntity<AvaliacaoDto>
        save(@Valid @RequestBody AvaliacaoDto dto, UriComponentsBuilder uriBuilder) {

        Optional<User> userOpt = userRepository.findById(dto.getUserId());
        Optional<Jogo> jogoOpt = jogoRepository.findById(dto.getJogoId());

        if (userOpt.isEmpty() || jogoOpt.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Avaliacao avaliacao = new Avaliacao();
        avaliacao.setId(new AvaliacaoId(dto.getUserId(), dto.getJogoId()));
        avaliacao.setUser(userOpt.get());
        avaliacao.setJogo(jogoOpt.get());
        avaliacao.setNota(dto.getNota());
        avaliacao.setData_avaliacao(dto.getData_avaliacao());

        Avaliacao salva = avaliacaoRepository.save(avaliacao);

        URI location = uriBuilder
                .path("/api/v1/avaliacoes/{userId}/{jogoId}")
                .buildAndExpand(dto.getUserId(), dto.getJogoId())
                .toUri();

        return ResponseEntity.created(location).body(new AvaliacaoDto(salva));
    }

    // -----------------------------------------------------------------------
    // PUT /api/v1/avaliacoes/{userId}/{jogoId}
    // Atualiza a nota de uma avaliação existente
    // -----------------------------------------------------------------------

    @PutMapping("/{userId}/{jogoId}")
    public ResponseEntity<AvaliacaoDto> update(@PathVariable Long userId,
                                               @PathVariable Long jogoId,
                                               @Valid @RequestBody AvaliacaoDto dto) {
        AvaliacaoId id = new AvaliacaoId(userId, jogoId);
        Optional<Avaliacao> avaliacaoOpt = avaliacaoRepository.findById(id);

        if (avaliacaoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Avaliacao avaliacao = avaliacaoOpt.get();
        avaliacao.setNota(dto.getNota());
        avaliacao.setData_avaliacao(dto.getData_avaliacao());

        Avaliacao atualizada = avaliacaoRepository.save(avaliacao);
        return ResponseEntity.ok(new AvaliacaoDto(atualizada));
    }

    // -----------------------------------------------------------------------
    // DELETE /api/v1/avaliacoes/{userId}/{jogoId}
    // Remove uma avaliação (caso precise futuramente)
    // -----------------------------------------------------------------------

    @DeleteMapping("/{userId}/{jogoId}")
    public ResponseEntity<Void> delete(@PathVariable Long userId,
                                       @PathVariable Long jogoId) {
        AvaliacaoId id = new AvaliacaoId(userId, jogoId);

        if (!avaliacaoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        avaliacaoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}