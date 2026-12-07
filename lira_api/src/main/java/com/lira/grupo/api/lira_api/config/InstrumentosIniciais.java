package com.lira.grupo.api.lira_api.config;

import com.lira.grupo.api.lira_api.entity.Instrumento;
import com.lira.grupo.api.lira_api.repository.InstrumentoRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Cadastra os instrumentos padrão quando a tabela está vazia.
 *
 * <p>O cadastro de professor no front escolhe instrumentos de {@code GET /instrumentos}; sem esta
 * carga, um banco novo (como o H2 em memória) não teria nenhuma opção. Se já houver instrumentos,
 * nada é alterado. Desligue com {@code app.seed.instrumentos=false}.</p>
 */
@Component
public class InstrumentosIniciais implements ApplicationRunner {

    private static final List<String[]> PADRAO = List.of(
            new String[]{"Piano", "Aulas de piano e teclado"},
            new String[]{"Violão", "Violão popular e erudito"},
            new String[]{"Canto", "Técnica vocal e interpretação"},
            new String[]{"Percussão", "Instrumentos de percussão e ritmo"},
            new String[]{"Bateria", "Bateria e coordenação rítmica"},
            new String[]{"Violino", "Violino e cordas friccionadas"},
            new String[]{"Flauta", "Flauta doce e transversal"},
            new String[]{"Musicalização", "Musicalização infantil e em grupo"}
    );

    private final InstrumentoRepository instrumentoRepository;
    private final boolean habilitado;

    public InstrumentosIniciais(
            InstrumentoRepository instrumentoRepository,
            @Value("${app.seed.instrumentos:true}") boolean habilitado
    ) {
        this.instrumentoRepository = instrumentoRepository;
        this.habilitado = habilitado;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!habilitado || instrumentoRepository.count() > 0) {
            return;
        }

        List<Instrumento> instrumentos = PADRAO.stream()
                .map(dados -> {
                    Instrumento instrumento = new Instrumento();
                    instrumento.setNome(dados[0]);
                    instrumento.setDescricao(dados[1]);
                    return instrumento;
                })
                .toList();

        instrumentoRepository.saveAll(instrumentos);
    }
}
