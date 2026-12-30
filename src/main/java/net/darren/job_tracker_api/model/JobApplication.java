package net.darren.job_tracker_api.model;

import java.time.LocalDateTime;

public record JobApplication(
        Long id,
        String company,
        String role,
        String url,
        LocalDateTime date,
        String salaryLow,
        String salaryHigh,
        String status, // Change to enum?
        String notes,
        LocalDateTime nextActionDate
) {
}
