package net.darren.job_tracker_api.controller;

import net.darren.job_tracker_api.data.JobApplicationRepo;
import net.darren.job_tracker_api.model.JobApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/application")
public class JobApplicationController {
    private final JobApplicationRepo jobApplicationRepo;

    public JobApplicationController(@Autowired JobApplicationRepo jobApplicationRepo) {
        this.jobApplicationRepo = jobApplicationRepo;
    }

    @GetMapping("/{jobId}")
    public ResponseEntity<JobApplication> getJobApplication(@PathVariable Long jobId) {
        Optional<JobApplication> result = jobApplicationRepo.findById(jobId);

        return result.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

}
