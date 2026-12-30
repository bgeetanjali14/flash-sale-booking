package com.geetanjali.flashsale;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityTest {
    @Autowired MockMvc mvc;

    @Test
    void loginIsNeeded() throws Exception {
        mvc.perform(get("/events")).andExpect(status().isUnauthorized());

        mvc.perform(post("/signup").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"asha\",\"password\":\"secret123\"}"))
                .andExpect(status().isCreated());

        mvc.perform(get("/events").with(httpBasic("asha", "secret123"))).andExpect(status().isOk());
        mvc.perform(get("/events").with(httpBasic("asha", "wrong"))).andExpect(status().isUnauthorized());
    }
}
