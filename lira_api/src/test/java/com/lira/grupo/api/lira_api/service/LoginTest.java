package com.lira.grupo.api.lira_api.service;

import com.jayway.jsonpath.JsonPath;
import com.lira.grupo.api.lira_api.entity.Endereco;
import com.lira.grupo.api.lira_api.repository.EnderecoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.cookie;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@TestPropertySource(properties = {
        "logging.level.org.springframework.web=DEBUG",
        "logging.level.org.springframework.security=DEBUG",
        "logging.level.org.hibernate.SQL=DEBUG"
})
class LoginTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private EnderecoRepository enderecoRepository;

    private Integer enderecoId;

    @BeforeEach
    void prepararEndereco() {
        Endereco endereco = new Endereco();
        endereco.setCep("04105060");
        endereco.setLogradouro("Rua Topázio");
        endereco.setNumero("258");
        enderecoId = enderecoRepository.save(endereco).getIdEndereco();
        System.out.println(">>> [SETUP] Endereco salvo com ID: " + enderecoId);
    }

    // ---------------------------------------------------------------- aluno

    @Test
    void deveCadastrarEAutenticarAluno() throws Exception {
        String email = emailUnico("aluno");
        cadastrarAluno(email, "senha123");

        login(email, "senha123", null)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.perfil").value("ALUNO"))
                .andExpect(jsonPath("$.email").value(email))
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(cookie().exists("authToken"));
    }

    @Test
    void deveRetornar401ParaSenhaInvalida() throws Exception {
        login("naoexiste@lira.com", "senha-errada", null)
                .andExpect(status().isUnauthorized());
    }

    // ------------------------------------------------------------ professor

    @Test
    void deveCadastrarEAutenticarProfessor() throws Exception {
        String email = emailUnico("professor");
        // E-mail com maiúsculas no cadastro: o login deve funcionar com o e-mail em minúsculas.
        cadastrarProfessor(email.toUpperCase(), "profSenha1");

        login(email, "profSenha1", null)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.perfil").value("PROFESSOR"))
                .andExpect(jsonPath("$.nome").value("Professor Teste"))
                .andExpect(cookie().exists("authToken"));
    }

    @Test
    void deveRetornar401ParaProfessorComSenhaErrada() throws Exception {
        String email = emailUnico("professor");
        cadastrarProfessor(email, "profSenha1");

        login(email, "outraSenha", null)
                .andExpect(status().isUnauthorized());
    }

    // ---------------------------------------------------------------- admin

    @Test
    void deveCadastrarEAutenticarAdmin() throws Exception {
        String email = emailUnico("admin");
        cadastrarAdmin(email, "adminSenha1");

        login(email, "adminSenha1", null)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.perfil").value("ADMIN"))
                .andExpect(jsonPath("$.nome").value("Admin Teste"))
                .andExpect(cookie().exists("authToken"));
    }

    // --------------------------------------------------------------- perfil

    @Test
    void deveRespeitarPerfilInformadoNoLogin() throws Exception {
        String email = emailUnico("aluno");
        cadastrarAluno(email, "senha123");

        // Senha certa, mas o usuário não é professor.
        login(email, "senha123", "PROFESSOR")
                .andExpect(status().isUnauthorized());

        // Perfil aceito sem diferenciar maiúsculas/minúsculas.
        login(email, "senha123", "aluno")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.perfil").value("ALUNO"));
    }

    @Test
    void mesmoEmailEmDoisPerfisUsaASenhaParaDecidir() throws Exception {
        String email = emailUnico("ambos");
        cadastrarAluno(email, "senhaDeAluno");
        cadastrarProfessor(email, "senhaDeProfessor");

        login(email, "senhaDeProfessor", null)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.perfil").value("PROFESSOR"));

        login(email, "senhaDeAluno", null)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.perfil").value("ALUNO"));
    }

    @Test
    void deveRetornar400ParaPerfilInexistente() throws Exception {
        login("alguem@lira.com", "senha123", "DIRETOR")
                .andExpect(status().isBadRequest());
    }

    // ---------------------------------------------------------------- token

    @Test
    void tokenIdentificaOPerfilNasRequisicoesSeguintes() throws Exception {
        String emailAluno = emailUnico("aluno");
        cadastrarAluno(emailAluno, "senha123");
        String tokenAluno = tokenDe(login(emailAluno, "senha123", null));

        String emailProfessor = emailUnico("professor");
        cadastrarProfessor(emailProfessor, "profSenha1");
        String tokenProfessor = tokenDe(login(emailProfessor, "profSenha1", null));

        mockMvc.perform(get("/alunos/me/aulas").header("Authorization", "Bearer " + tokenAluno))
                .andExpect(status().isOk());

        mockMvc.perform(get("/alunos/me/aulas").header("Authorization", "Bearer " + tokenProfessor))
                .andExpect(status().isForbidden());

        mockMvc.perform(get("/alunos/me/aulas"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void authMeDevolveQuemEstaLogadoOu401() throws Exception {
        String email = emailUnico("professor");
        cadastrarProfessor(email, "profSenha1");
        String token = tokenDe(login(email, "profSenha1", null));

        mockMvc.perform(get("/auth/me").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.perfil").value("PROFESSOR"))
                .andExpect(jsonPath("$.email").value(email))
                .andExpect(jsonPath("$.token").doesNotExist());

        mockMvc.perform(get("/auth/me"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/auth/me").header("Authorization", "Bearer token-invalido"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void naoDeveDevolverSenhaDoAdminNoCadastro() throws Exception {
        String email = emailUnico("admin");

        mockMvc.perform(post("/admins")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(adminJson(email, "adminSenha1")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.adminSenha").doesNotExist());
    }

    // -------------------------------------------------------------- helpers

    private String emailUnico(String prefixo) {
        return prefixo + Math.abs(System.nanoTime()) + "@lira.com";
    }

    private ResultActions login(String email, String senha, String perfil) throws Exception {
        String perfilJson = perfil == null ? "" : ", \"perfil\": \"%s\"".formatted(perfil);
        String json = """
                {
                  "email": "%s",
                  "senha": "%s"%s
                }
                """.formatted(email, senha, perfilJson);

        return mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andDo(print());
    }

    private String tokenDe(ResultActions login) throws Exception {
        String corpo = login.andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return JsonPath.read(corpo, "$.token");
    }

    private void cadastrarAluno(String email, String senha) throws Exception {
        long marcador = Math.abs(System.nanoTime());
        String cpf = String.format("%011d", marcador % 100_000_000_000L);

        String json = """
                {
                  "alunoNome": "Aluno Teste",
                  "alunoEmail": "%s",
                  "alunoSenha": "%s",
                  "alunoCpf": "%s",
                  "dataDeNascimento": "1999-12-02",
                  "alunoPossuiResponsavel": false,
                  "fkEndereco": %d
                }
                """.formatted(email, senha, cpf, enderecoId);

        mockMvc.perform(post("/alunos/cadastrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andDo(print())
                .andExpect(status().isCreated());
    }

    private void cadastrarProfessor(String email, String senha) throws Exception {
        String json = """
                {
                  "nome": "Professor Teste",
                  "email": "%s",
                  "senha": "%s",
                  "telefone": "11911111111",
                  "fkEndereco": %d
                }
                """.formatted(email, senha, enderecoId);

        mockMvc.perform(post("/professores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andDo(print())
                .andExpect(status().isCreated());
    }

    private void cadastrarAdmin(String email, String senha) throws Exception {
        mockMvc.perform(post("/admins")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(adminJson(email, senha)))
                .andDo(print())
                .andExpect(status().isCreated());
    }

    private String adminJson(String email, String senha) {
        return """
                {
                  "criadoEm": "2026-12-06T10:00:00",
                  "atualizadoEm": "2026-12-06T10:00:00",
                  "adminNome": "Admin Teste",
                  "adminEmail": "%s",
                  "adminSenha": "%s",
                  "fkEndereco": %d
                }
                """.formatted(email, senha, enderecoId);
    }
}
