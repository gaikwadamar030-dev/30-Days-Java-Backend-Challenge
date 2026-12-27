package com.amar.employeeapi;

import com.fasterxml.jackson.databind.ObjectMapper;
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
class EmployeeApiTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;

    @Test
    void createReadSearchUpdateDelete() throws Exception {
        String response = mvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"Amar","department":"IT","salary":45000}
                    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Amar"))
                .andExpect(jsonPath("$.salary").value(45000))
                .andReturn().getResponse().getContentAsString();
        int id = mapper.readTree(response).get("id").asInt();

        mvc.perform(get("/api/employees")).andExpect(status().isOk());
        mvc.perform(get("/api/employees/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));
        mvc.perform(get("/api/employees/search").param("department", "it"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].department").value("IT"));
        mvc.perform(put("/api/employees/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"Amar","department":"IT","salary":50000}
                    """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.salary").value(50000));
        mvc.perform(delete("/api/employees/{id}", id))
                .andExpect(status().isNoContent());
        mvc.perform(get("/api/employees/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void rejectNegativeSalary() throws Exception {
        mvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"name":"Amar","department":"IT","salary":-100}
                    """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Salary must be positive"));
    }
}
