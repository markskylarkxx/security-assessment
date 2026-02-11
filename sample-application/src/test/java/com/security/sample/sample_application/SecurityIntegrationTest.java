//package com.security.sample.sample_application;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.security.core.dto.LoginRequest;
//import com.security.core.dto.LoginResponse;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.json.AutoConfigureJson;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.MvcResult;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//@AutoConfigureJson
//public class SecurityIntegrationTest {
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
//    public void setup() throws Exception {
//        // Get user token - FIXED: Set credentials
//        LoginRequest userRequest = new LoginRequest();
//        userRequest.setUsername("user");
//        userRequest.setPassword("user123");
//
//        MvcResult userResult = mockMvc.perform(post("/api/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(userRequest)))
//                .andExpect(status().isOk())
//                .andReturn();
//
//        LoginResponse userResponse = objectMapper.readValue(
//                userResult.getResponse().getContentAsString(),
//                LoginResponse.class
//        );
//        userToken = userResponse.getToken();
//
//        // Get admin token - FIXED: Set credentials
//        LoginRequest adminRequest = new LoginRequest();
//        adminRequest.setUsername("admin");
//        adminRequest.setPassword("admin123");
//
//        MvcResult adminResult = mockMvc.perform(post("/api/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(adminRequest)))
//                .andExpect(status().isOk())
//                .andReturn();
//
//        LoginResponse adminResponse = objectMapper.readValue(
//                adminResult.getResponse().getContentAsString(),
//                LoginResponse.class
//        );
//        adminToken = adminResponse.getToken();
//    }
//
//    @Test
//    public void publicEndpoint_NoAuth_Returns200() throws Exception {
//        mockMvc.perform(get("/api/public/health"))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Service is healthy"));
//    }
//
//    @Test
//    public void userEndpoint_WithValidToken_Returns200() throws Exception {
//        mockMvc.perform(get("/api/user/me")
//                        .header("Authorization", "Bearer " + userToken))
//                .andExpect(status().isOk())
//                .andExpect(content().string(org.hamcrest.Matchers.containsString("Hello, user")));
//    }
//
//    @Test
//    public void userEndpoint_WithoutToken_Returns401() throws Exception {
//        mockMvc.perform(get("/api/user/me"))
//                .andExpect(status().isUnauthorized());
//    }
//
//    @Test
//    public void adminEndpoint_WithUserToken_Returns403() throws Exception {
//        mockMvc.perform(get("/api/admin/users")
//                        .header("Authorization", "Bearer " + userToken))
//                .andExpect(status().isForbidden());
//    }
//
//    @Test
//    public void adminEndpoint_WithAdminToken_Returns200() throws Exception {
//        mockMvc.perform(get("/api/admin/users")
//                        .header("Authorization", "Bearer " + adminToken))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$").isArray());
//    }
//
//    @Test
//    public void adminEndpoint_WithoutToken_Returns401() throws Exception {
//        mockMvc.perform(get("/api/admin/users"))
//                .andExpect(status().isUnauthorized());
//    }
//
//    @Test
//    public void invalidToken_Returns401() throws Exception {
//        mockMvc.perform(get("/api/user/me")
//                        .header("Authorization", "Bearer invalid.token.here"))
//                .andExpect(status().isUnauthorized());
//    }
//}