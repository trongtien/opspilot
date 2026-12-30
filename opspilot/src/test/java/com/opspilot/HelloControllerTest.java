package com.opspilot;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import com.opspilot.App;

import static io.restassured.RestAssured.when;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;

@SpringBootTest(classes = App.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "spring.datasource.url=jdbc:h2:mem:api;DB_CLOSE_ON_EXIT=FALSE")
public class HelloControllerTest {
    @Value("${local.server.port}")
    int port;

    @BeforeEach
    public void setUp() throws Exception {
        RestAssured.port = port;
    }

    @Test
    public void testHello() {
        when().get("/").then()
                .statusCode(200)
                .body("data", is("helo work"))
                .body("meta.status", is(200))
                .body("meta.message", is("Success"));
    }

    @Test
    public void testCalcRouteIsNotFound() {
        when().get("/calc").then()
                .statusCode(404)
                .body("meta.status", is(404))
                .body("meta.code", is("CODE_NOT_FOUND"))
                .body("meta.message", is("Not found"))
                .body("meta.error", nullValue());
    }
}