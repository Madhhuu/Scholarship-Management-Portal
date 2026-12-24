package com.scholarship.day42;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ApplicationController.class)
@Import({SecurityConfig.class, ApiExceptionHandler.class})
class ApplicationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ApplicationService service;

    @Test
    void getApplication_admin_returns200() throws Exception {
        when(service.getById(7L))
                .thenReturn(new ApplicationResponse(7L, 101L, 501L, "SUBMITTED"));

        mockMvc.perform(get("/api/applications/7").with(user("admin").roles("ADMIN")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(7))
                .andExpect(jsonPath("$.studentId").value(101))
                .andExpect(jsonPath("$.status").value("SUBMITTED"));
    }

    @Test
    void createApplication_student_returns201() throws Exception {
        when(service.create(any(CreateApplicationRequest.class)))
                .thenReturn(new ApplicationResponse(8L, 101L, 501L, "SUBMITTED"));

        mockMvc.perform(post("/api/applications")
                        .with(user("student").roles("STUDENT"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"studentId\":101,\"schemeId\":501}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(8))
                .andExpect(jsonPath("$.status").value("SUBMITTED"));
    }

    @Test
    void createApplication_invalidBody_returns400() throws Exception {
        mockMvc.perform(post("/api/applications")
                        .with(user("student").roles("STUDENT"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"studentId\":0,\"schemeId\":null}"))
                .andExpect(status().isBadRequest());

        verify(service, never()).create(any(CreateApplicationRequest.class));
    }

    @Test
    void getApplication_unauthenticated_returns401() throws Exception {
        mockMvc.perform(get("/api/applications/7"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void createApplication_wrongRole_returns403() throws Exception {
        mockMvc.perform(post("/api/applications")
                        .with(user("admin").roles("ADMIN"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"studentId\":101,\"schemeId\":501}"))
                .andExpect(status().isForbidden());

        verify(service, never()).create(any(CreateApplicationRequest.class));
    }

    @Test
    void getApplication_missing_returns404() throws Exception {
        when(service.getById(999L)).thenThrow(new ApplicationNotFoundException(999L));

        mockMvc.perform(get("/api/applications/999").with(user("admin").roles("ADMIN")))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Application not found: 999"));
    }
}
