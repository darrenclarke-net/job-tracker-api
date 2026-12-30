package net.darren.job_tracker_api.controller;

import net.darren.job_tracker_api.model.JobApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/application")
public class JobApplicationController {

    @GetMapping("/{jobId}")
    private ResponseEntity<JobApplication> getJobApplication(@PathVariable String jobId) {
        JobApplication result = new JobApplication(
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
        );

        return ResponseEntity.ok(result);
    }

}
