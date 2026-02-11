//package com.security.sample.sample_application.integration;
//
//// test/java/com/security/sample/sample_application/integration/SecurityIntegrationTest.java
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.security.core.dto.LoginRequest;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.MvcResult;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//class SecurityIntegrationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    private String userToken;
//    private String adminToken;
//
//    @BeforeEach
//    void setUp() throws Exception {
//        // Login as user to get token
//        userToken = loginAndGetToken("user", "user123");
//
//        // Login as admin to get token
//        adminToken = loginAndGetToken("admin", "admin123");
//    }
//
//    private String loginAndGetToken(String username, String password) throws Exception {
//        LoginRequest loginRequest = new LoginRequest();
//        loginRequest.setUsername(username);
//        loginRequest.setPassword(password);
//
//        MvcResult result = mockMvc.perform(post("/api/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(loginRequest)))
//                .andExpect(status().isOk())
//                .andReturn();
//
//        String response = result.getResponse().getContentAsString();
//        return objectMapper.readTree(response).get("token").asText();
//    }
//
//    @Test
//    void publicEndpoint_ShouldBeAccessibleWithoutToken() throws Exception {
//        mockMvc.perform(get("/api/public/health"))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Service is healthy"));
//    }
//
//    @Test
//    void userEndpoint_WithoutToken_ShouldReturn401() throws Exception {
//        mockMvc.perform(get("/api/user/me"))
//                .andExpect(status().isUnauthorized());
//    }
//
//    @Test
//    void userEndpoint_WithValidToken_ShouldReturn200() throws Exception {
//        mockMvc.perform(get("/api/user/me")
//                        .header("Authorization", "Bearer " + userToken))
//                .andExpect(status().isOk())
//                .andExpect(content().string(org.hamcrest.Matchers.containsString("Hello")));
//    }
//
//    @Test
//    void adminEndpoint_WithUserToken_ShouldReturn403() throws Exception {
//        mockMvc.perform(get("/api/admin/users")
//                        .header("Authorization", "Bearer " + userToken))
//                .andExpect(status().isForbidden());
//    }
//
//    @Test
//    void adminEndpoint_WithAdminToken_ShouldReturn200() throws Exception {
//        mockMvc.perform(get("/api/admin/users")
//                        .header("Authorization", "Bearer " + adminToken))
//                .andExpect(status().isOk());
//    }
//
//    @Test
//    void login_WithInvalidCredentials_ShouldReturn401() throws Exception {
//        LoginRequest loginRequest = new LoginRequest();
//        loginRequest.setUsername("user");
//        loginRequest.setPassword("wrongpassword");
//
//        mockMvc.perform(post("/api/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(loginRequest)))
//                .andExpect(status().isUnauthorized())
//                .andExpect(jsonPath("$.message").value("Invalid username or password"));
//    }
//
//    @Test
//    void invalidToken_ShouldReturn401() throws Exception {
//        mockMvc.perform(get("/api/user/me")
//                        .header("Authorization", "Bearer invalid.token.here"))
//                .andExpect(status().isUnauthorized());
//    }
//}
