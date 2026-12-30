package com.amar.backend;

import com.amar.backend.day22.Account;
import com.amar.backend.day22.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BackendApiTest {
    @Autowired MockMvc mvc;
    @Autowired AccountRepository accounts;

    @BeforeEach
    void resetBalances() {
        accounts.saveAllAndFlush(List.of(
                new Account(1L, new BigDecimal("10000.00")),
                new Account(2L, new BigDecimal("5000.00"))));
    }

    @Test
    void paginationSortingAndSearch() throws Exception {
        mvc.perform(get("/employees").param("page", "0").param("size", "3")
                .param("sortBy", "salary").param("direction", "desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.employees.length()").value(3))
                .andExpect(jsonPath("$.employees[0].id").value(103))
                .andExpect(jsonPath("$.employees[1].salary").value(45000))
                .andExpect(jsonPath("$.totalElements").value(10))
                .andExpect(jsonPath("$.totalPages").value(4));
        mvc.perform(get("/employees").param("name", "AMAR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(1));
        mvc.perform(get("/employees").param("size", "0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void commitTransfer() throws Exception {
        mvc.perform(post("/transfers").contentType(MediaType.APPLICATION_JSON)
                .content("""
                  {"fromId":1,"toId":2,"amount":1000,"simulateFailure":false}
                  """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.fromBalance").value(9000))
                .andExpect(jsonPath("$.toBalance").value(6000));
        mvc.perform(get("/accounts"))
                .andExpect(jsonPath("$[0].balance").value(9000))
                .andExpect(jsonPath("$[1].balance").value(6000));
    }

    @Test
    void rollbackRestoresBothBalances() throws Exception {
        mvc.perform(post("/transfers").contentType(MediaType.APPLICATION_JSON)
                .content("""
                  {"fromId":1,"toId":2,"amount":1000,"simulateFailure":true}
                  """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
        mvc.perform(get("/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].balance").value(10000))
                .andExpect(jsonPath("$[1].balance").value(5000));
    }

    @Test
    void missingEmployeeError() throws Exception {
        mvc.perform(get("/employees/105"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Employee with ID 105 not found"))
                .andExpect(jsonPath("$.path").value("/employees/105"));
    }
}
