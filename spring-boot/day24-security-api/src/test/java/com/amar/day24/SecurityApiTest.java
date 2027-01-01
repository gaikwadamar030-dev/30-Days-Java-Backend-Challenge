package com.amar.day24;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
    "DEMO_STUDENT_PASSWORD=student-test-only",
    "DEMO_COMPANY_PASSWORD=company-test-only",
    "DEMO_ADMIN_PASSWORD=admin-test-only"
})
@AutoConfigureMockMvc
class SecurityApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void publicEndpointNeedsNoLogin() throws Exception {
        mvc.perform(get("/api/public")).andExpect(status().isOk());
    }

    @Test
    void studentCanAccessStudentDashboard() throws Exception {
        mvc.perform(get("/api/student").with(httpBasic("student", "student-test-only")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Student dashboard"));
    }

    @Test
    void studentCannotAccessAdminDashboard() throws Exception {
        mvc.perform(get("/api/admin").with(httpBasic("student", "student-test-only")))
                .andExpect(status().isForbidden());
    }

    @Test
    void companyCanAccessCompanyDashboard() throws Exception {
        mvc.perform(get("/api/company").with(httpBasic("company", "company-test-only")))
                .andExpect(status().isOk());
    }

    @Test
    void adminCanAccessAdminDashboard() throws Exception {
        mvc.perform(get("/api/admin").with(httpBasic("admin", "admin-test-only")))
                .andExpect(status().isOk());
    }

    @Test
    void incorrectPasswordReturnsUnauthorized() throws Exception {
        mvc.perform(get("/api/student").with(httpBasic("student", "wrong")))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void protectedEndpointRequiresLogin() throws Exception {
        mvc.perform(get("/api/profile")).andExpect(status().isUnauthorized());
    }

    @Test
    void profileReturnsAuthenticatedUser() throws Exception {
        mvc.perform(get("/api/profile").with(httpBasic("student", "student-test-only")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("student"))
                .andExpect(jsonPath("$.roles[0]").value("ROLE_STUDENT"));
    }
}
