package com.day1.day2_phase1;

import com.day1.day2_phase1.dto.AuthRequestDto;
import com.day1.day2_phase1.dto.DepartmentRequestDto;
import com.day1.day2_phase1.dto.EmployeeRequestDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class IntegrationSecurityTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Module 07: Should return 401 Unauthorized when requesting protected endpoints without credentials")
    void testUnauthorizedAccess() throws Exception {
        mockMvc.perform(get("/employees"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("Module 07: HTTP Basic authentication for USER role")
    void testBasicAuthUser() throws Exception {
        mockMvc.perform(get("/employees").with(httpBasic("user", "password")))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Module 07: USER role accessing ADMIN endpoint should return 403 Forbidden")
    void testUserAccessingAdminEndpointForbidden() throws Exception {
        mockMvc.perform(get("/admin/stats").with(httpBasic("user", "password")))
                .andExpect(status().isForbidden());
    }

    @Test
    @DisplayName("Module 07: ADMIN role accessing ADMIN endpoint should return 200 OK")
    void testAdminAccessingAdminEndpointSuccess() throws Exception {
        mockMvc.perform(get("/admin/stats").with(httpBasic("admin", "admin123")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    @DisplayName("Module 08: Full JWT Login and Access Flow")
    void testJwtLoginAndProtectedAccessFlow() throws Exception {
        AuthRequestDto loginRequest = new AuthRequestDto("user", "password");

        MvcResult loginResult = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.refreshToken").exists())
                .andReturn();

        String responseString = loginResult.getResponse().getContentAsString();
        String jwtToken = objectMapper.readTree(responseString).get("token").asText();

        // Use JWT token to access protected /employees endpoint
        mockMvc.perform(get("/employees")
                        .header("Authorization", "Bearer " + jwtToken))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Module 05 & 06: Create Department, Employee, Bean Validation, and 404 Exception Handling")
    @WithMockUser(username = "admin", roles = {"ADMIN"})
    void testDepartmentEmployeeCrudAndValidation() throws Exception {
        // 1. Create Department
        DepartmentRequestDto deptDto = new DepartmentRequestDto("Engineering", "Floor 4");
        MvcResult deptResult = mockMvc.perform(post("/departments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(deptDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Engineering"))
                .andReturn();

        Long deptId = objectMapper.readTree(deptResult.getResponse().getContentAsString()).get("id").asLong();

        // 2. Create Employee in Department
        EmployeeRequestDto empDto = new EmployeeRequestDto("Bob Martin", "bob@example.com", 85000.0, deptId);
        MvcResult empResult = mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(empDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Bob Martin"))
                .andExpect(jsonPath("$.departmentName").value("Engineering"))
                .andReturn();

        Long empId = objectMapper.readTree(empResult.getResponse().getContentAsString()).get("id").asLong();

        // 3. Retrieve Employee by ID
        mockMvc.perform(get("/employees/" + empId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("bob@example.com"));

        // 4. Test Bean Validation failure (400 Bad Request)
        EmployeeRequestDto invalidDto = new EmployeeRequestDto("", "invalid-email", -100.0, deptId);
        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"));

        // 5. Test 404 ResourceNotFoundException
        mockMvc.perform(get("/employees/99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"));
    }
}
