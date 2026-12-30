package net.darren.job_tracker_api.controller;

import net.darren.job_tracker_api.model.JobApplication;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDateTime;

@SpringBootTest
@Transactional
class JobApplicationControllerTest {

    @Autowired
    private WebApplicationContext applicationContext;
    private RestTestClient restTestClient;

    @BeforeEach
    void beforeEach() {
        restTestClient = RestTestClient.bindToApplicationContext(applicationContext).build();
    }

    @Test
    void getJobApplication() {

        restTestClient.get()
                .uri("/application/1")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(JobApplication.class)
                .isEqualTo(
                        new JobApplication(
                                1L,
                                "Test Company",
                                "Senior Programmer",
                                "http://localhost:8080",
                                LocalDateTime.of(2026, 12, 12, 10, 0),
                                "0",
                                "10000",
                                "Started",
                                "No Notes",
                                LocalDateTime.of(2026, 12, 14, 10, 0)
                        )
                );
    }
}