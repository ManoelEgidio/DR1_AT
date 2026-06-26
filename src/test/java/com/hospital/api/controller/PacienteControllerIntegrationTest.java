package com.hospital.api.controller;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.api.repository.PacienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PacienteControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PacienteRepository pacienteRepository;

    @BeforeEach
    void setUp() {
        pacienteRepository.deleteAll();
    }

    @Test
    void deveCadastrarBuscarListarEExcluirPacientePelaApi() throws Exception {
        String json = """
                {
                  "nome": "Maria Oliveira",
                  "cpf": "98765432100",
                  "dataNascimento": "1990-08-20",
                  "telefone": "(11) 99999-2222"
                }
                """;

        MvcResult cadastro = mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome", is("Maria Oliveira")))
                .andExpect(jsonPath("$.cpf", is("98765432100")))
                .andReturn();

        JsonNode body = objectMapper.readTree(cadastro.getResponse().getContentAsString());
        long id = body.get("id").asLong();

        mockMvc.perform(get("/pacientes/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is((int) id)))
                .andExpect(jsonPath("$.nome", is("Maria Oliveira")))
                .andExpect(jsonPath("$.dataNascimento", is("1990-08-20")));

        mockMvc.perform(get("/pacientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is((int) id)))
                .andExpect(jsonPath("$[0].telefone", is("(11) 99999-2222")));

        mockMvc.perform(delete("/pacientes/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/pacientes/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.erro", is("Paciente nao encontrado")));
    }
}
