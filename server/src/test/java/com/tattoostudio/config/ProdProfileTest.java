package com.tattoostudio.config;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

import com.tattoostudio.support.ApiTest;

/** The "prod" profile: no API docs, no cross-site API calls, and no start without a real token secret. */
@ActiveProfiles("prod") // on top of "test"
@TestPropertySource(properties = "app.jwt.secret=a-test-secret-that-is-long-enough-1234567890")
class ProdProfileTest extends ApiTest {

    @Test
    void apiDocsAreHidden() throws Exception {
        // No OpenAPI description any more: the address just gets the React app (its "page not found")
        mvc.perform(get("/v3/api-docs")).andExpect(content().string(not(containsString("openapi"))));
        mvc.perform(get("/swagger-ui/index.html")).andExpect(status().isNotFound());
        mvc.perform(get("/api/flash")).andExpect(status().isOk());
    }

    @Test
    void otherSitesCannotCallTheApi() throws Exception {
        // Not even the local dev server: in production the website and the API share one address
        mvc.perform(options("/api/auth/login").header("Origin", "http://localhost:5173")
                .header("Access-Control-Request-Method", "POST")).andExpect(status().isForbidden());
        mvc.perform(get("/api/flash").header("Origin", "https://evil.example")).andExpect(status().isForbidden());
        mvc.perform(get("/api/flash").header("Origin", "http://localhost")).andExpect(status().isOk());
    }

    @Test
    void refusesToStartWithoutATokenSecret() {
        assertThatThrownBy(() -> new JwtConfig("", true)).hasMessageContaining("APP_JWT_SECRET");
        assertThatThrownBy(() -> new JwtConfig("too-short", true)).isInstanceOf(IllegalStateException.class);
    }
}
