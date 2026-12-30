package net.darren.job_tracker_api.controller;

import net.darren.job_tracker_api.model.JobApplication;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.time.LocalDateTime;

@SpringBootTest
class JobApplicationControllerTest {

    private RestTestClient restTemplate;

    @BeforeEach
    void beforeEach() {
        restTemplate = RestTestClient.bindToController(JobApplicationController.class).build();
    }

    @Test
    void getJobApplication() {

        restTemplate.get()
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