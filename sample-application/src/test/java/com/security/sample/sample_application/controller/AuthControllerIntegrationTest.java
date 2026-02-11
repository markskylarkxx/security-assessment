//package com.security.sample.sample_application.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.security.core.dto.LoginRequest;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.json.AutoConfigureJson;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.autoconfigure.json.AutoConfigureJson;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@SpringBootTest
//@AutoConfigureJson
//public class AuthControllerIntegrationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @Test
//    public void login_WithValidUserCredentials_ReturnsJwtToken() throws Exception {
//        LoginRequest request = new LoginRequest();
//        request.setUsername("user");
//        request.setPassword("user123");
//
//        mockMvc.perform(post("/api/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(request)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.token").exists())
//                .andExpect(jsonPath("$.username").value("user"))
//                .andExpect(jsonPath("$.message").value("Login successful"));
//    }
//
//    @Test
//    public void login_WithValidAdminCredentials_ReturnsAdminToken() throws Exception {
//        LoginRequest request = new LoginRequest();
//        request.setUsername("admin");
//        request.setPassword("admin123");
//
//        mockMvc.perform(post("/api/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(request)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.token").exists())
//                .andExpect(jsonPath("$.username").value("admin"))
//                .andExpect(jsonPath("$.message").value("Login successful"));
//    }
//
//    @Test
//    public void login_WithInvalidCredentials_Returns401() throws Exception {
//        LoginRequest request = new LoginRequest();
//        request.setUsername("user");
//        request.setPassword("wrongpassword");
//
//        mockMvc.perform(post("/api/auth/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(request)))
//                .andExpect(status().isUnauthorized());
//    }
//}