package com.jr.heroes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
class HeroesApplicationTests {

    @Autowired
    private WebApplicationContext context;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void apiSuperpoderYBusquedaPorPoder() throws Exception {
        mockMvc.perform(get("/api/superpoder"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)));

        mockMvc.perform(get("/api/heroe/poder").param("nombre", "Vuelo"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].alias").value("Capitana Volcán"))
                .andExpect(jsonPath("$[1].alias").value("Colibrí Veloz"));
    }

    @Test
    void vistaListaDetalleYBuscadorDeHeroes() throws Exception {
        mockMvc.perform(get("/heroes"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("/heroes/1")))
                .andExpect(content().string(containsString("/heroes/buscar")));

        mockMvc.perform(get("/heroes/1"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Capitana Volcán")))
                .andExpect(content().string(containsString("Latacunga")))
                .andExpect(content().string(containsString("Vuelo")))
                .andExpect(content().string(containsString("Nivel 70")));

        mockMvc.perform(get("/heroes/4"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Cadete Cóndor")))
                .andExpect(content().string(containsString("Aún está entrenando")));

        mockMvc.perform(get("/heroes/buscar").param("nombre", "Vuelo"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Héroes con el poder: Vuelo")))
                .andExpect(content().string(containsString("Capitana Volcán")))
                .andExpect(content().string(containsString("Colibrí Veloz")));
    }
}
