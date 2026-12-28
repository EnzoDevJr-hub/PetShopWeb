package br.com.petshop.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ApiTest {
    @Autowired MockMvc mvc;

    @Test
    void clienteSemNomeDeveRetornar400() throws Exception {
        mvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\":\" \",\"telefone\":\"(13) 99999-0000\"}"))
           .andExpect(status().isBadRequest())
           .andExpect(jsonPath("$.erro").exists());
    }

    @Test
    void clienteValidoDeveRetornar201() throws Exception {
        mvc.perform(post("/api/clientes").contentType(MediaType.APPLICATION_JSON)
                .content("{\"nome\":\"Bia\",\"telefone\":\"(13) 98888-7777\"}"))
           .andExpect(status().isCreated())
           .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void precoDoBanhoGrandeDeveSer64() throws Exception {
        mvc.perform(get("/api/preco").param("servico", "BANHO").param("porte", "GRANDE"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$").value(64.0));
    }
}
