package com.totebagz.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("demo")
class SeededAccountsIntegrationTest {
    @Autowired private TestRestTemplate rest;

    @Test
    void seedsAdminAndCustomerAccounts() {
        ResponseEntity<ApiController.UserView> admin=login("admin@totebagz.local","Admin12345!");
        ResponseEntity<ApiController.UserView> customer=login("customer@totebagz.local","Customer12345!");

        assertThat(admin.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(admin.getBody()).isNotNull().extracting(ApiController.UserView::role).isEqualTo("ADMIN");
        assertThat(customer.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(customer.getBody()).isNotNull().extracting(ApiController.UserView::role).isEqualTo("CUSTOMER");
    }

    private ResponseEntity<ApiController.UserView> login(String email,String password) {
        return rest.postForEntity("/api/auth/login",Map.of("email",email,"password",password),ApiController.UserView.class);
    }
}
