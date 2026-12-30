package net.darren.job_tracker_api.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;

import java.time.LocalDateTime;

public record JobApplication(
        @Id Long id,
        String company,
        String role,
        String url,
        @Column("APPLICATION_DATE") LocalDateTime date,
        String salaryLow,
        String salaryHigh,
        String status, // Change to enum?
        String notes,
        LocalDateTime nextActionDate
) {
}
