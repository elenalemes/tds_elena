package br.edu.ifsul.cstsi.tds_elena.habilidade;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class HabilidadeRepositoryTest {

    @Autowired
    private HabilidadeRepository habilidadeRepository;

    @Test
    void testSalvarHabilidade() {
        Habilidade h = new Habilidade();
        h.setNome_habilidade("Habilidade de Teste");
        Habilidade salva = habilidadeRepository.save(h);
        assertNotNull(salva.getId());
    }
}
