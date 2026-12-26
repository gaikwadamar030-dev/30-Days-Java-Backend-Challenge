package com.amar.challenge;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BackendChallengeApplicationTest {
    @Autowired MockMvc mvc;

    @Test void studentCrud() throws Exception {
        mvc.perform(post("/api/students").contentType(MediaType.APPLICATION_JSON)
            .content("{\"name\":\"Amar\",\"email\":\"amar@example.com\",\"course\":\"Java\"}"))
            .andExpect(status().isCreated()).andExpect(jsonPath("$.id").exists());
        mvc.perform(get("/api/students")).andExpect(status().isOk()).andExpect(jsonPath("$").isArray());
    }

    @Test void missingStudent() throws Exception {
        mvc.perform(get("/api/students/999999")).andExpect(status().isNotFound())
            .andExpect(jsonPath("$.message").exists());
    }

    @Test void pagination() throws Exception {
        mvc.perform(get("/api/employees").param("size", "2").param("sortBy", "salary"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.content").isArray());
        mvc.perform(get("/api/employees").param("size", "0")).andExpect(status().isBadRequest());
    }

    @Test void validation() throws Exception {
        mvc.perform(post("/api/students/validate").contentType(MediaType.APPLICATION_JSON)
            .content("{\"name\":\"Amar\",\"email\":\"amar@example.com\",\"age\":22}"))
            .andExpect(status().isOk());
        mvc.perform(post("/api/students/validate").contentType(MediaType.APPLICATION_JSON)
            .content("{\"name\":\"\",\"email\":\"wrong\",\"age\":16}"))
            .andExpect(status().isBadRequest()).andExpect(jsonPath("$.name").exists())
            .andExpect(jsonPath("$.email").exists()).andExpect(jsonPath("$.age").exists());
    }
}
