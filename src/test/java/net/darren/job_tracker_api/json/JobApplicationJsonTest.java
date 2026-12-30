package net.darren.job_tracker_api.json;

import net.darren.job_tracker_api.model.JobApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.json.JsonContent;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
public class JobApplicationJsonTest {

    @Autowired
    private JacksonTester<JobApplication> json;
    private JobApplication jobApplication;

    JobApplicationJsonTest() {
        jobApplication = new JobApplication(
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
    }

    @Test
    void jobApplicationSerializationTest() throws IOException {
        JsonContent<JobApplication> jobApplicationJson = json.write(jobApplication);

        assertThat(jobApplicationJson).hasJsonPathNumberValue("@.id");
        assertThat(jobApplicationJson).extractingJsonPathNumberValue("@.id").isEqualTo(1);

        assertThat(jobApplicationJson).hasJsonPathStringValue("@.company");
        assertThat(jobApplicationJson).extractingJsonPathStringValue("@.company").isEqualTo("Test Company");

        assertThat(jobApplicationJson).hasJsonPathStringValue("@.role");
        assertThat(jobApplicationJson).extractingJsonPathStringValue("@.role").isEqualTo("Senior Programmer");

        assertThat(jobApplicationJson).hasJsonPathStringValue("@.url");
        assertThat(jobApplicationJson).extractingJsonPathStringValue("@.url").isEqualTo("http://localhost:8080");

        assertThat(jobApplicationJson).hasJsonPathStringValue("@.date");
        assertThat(jobApplicationJson).extractingJsonPathValue("@.date").isEqualTo("2026-12-12T10:00:00");

        assertThat(jobApplicationJson).hasJsonPathStringValue("@.salaryLow");
        assertThat(jobApplicationJson).extractingJsonPathStringValue("@.salaryLow").isEqualTo("0");

        assertThat(jobApplicationJson).hasJsonPathStringValue("@.salaryHigh");
        assertThat(jobApplicationJson).extractingJsonPathStringValue("@.salaryHigh").isEqualTo("10000");

        assertThat(jobApplicationJson).hasJsonPathStringValue("@.status");
        assertThat(jobApplicationJson).extractingJsonPathStringValue("@.status").isEqualTo("Started");

        assertThat(jobApplicationJson).hasJsonPathStringValue("@.notes");
        assertThat(jobApplicationJson).extractingJsonPathStringValue("@.notes").isEqualTo("No Notes");

        assertThat(jobApplicationJson).hasJsonPathStringValue("@.nextActionDate");
        assertThat(jobApplicationJson).extractingJsonPathValue("@.nextActionDate").isEqualTo("2026-12-14T10:00:00");
    }

    @Test
    void jobApplicationDeSerializationTest() throws IOException {
        String expected = """
                {
                    "id": 1,
                    "company": "Test Company",
                    "role": "Senior Programmer",
                    "url": "http://localhost:8080",
                    "date": "2026-12-12T10:00:00",
                    "salaryLow": "0",
                    "salaryHigh": "10000",
                    "status": "Started",
                    "notes": "No Notes",
                    "nextActionDate": "2026-12-14T10:00:00"
                }
        """;

        assertThat(json.parseObject(expected).id()).isEqualTo(1L);
        assertThat(json.parseObject(expected).company()).isEqualTo("Test Company");
        assertThat(json.parseObject(expected).role()).isEqualTo("Senior Programmer");
        assertThat(json.parseObject(expected).url()).isEqualTo("http://localhost:8080");
        assertThat(json.parseObject(expected).date()).isEqualTo(LocalDateTime.of(2026, 12, 12, 10, 0));
        assertThat(json.parseObject(expected).salaryLow()).isEqualTo("0");
        assertThat(json.parseObject(expected).salaryHigh()).isEqualTo("10000");
        assertThat(json.parseObject(expected).status()).isEqualTo("Started");
        assertThat(json.parseObject(expected).notes()).isEqualTo("No Notes");
        assertThat(json.parseObject(expected).nextActionDate()).isEqualTo(LocalDateTime.of(2026, 12, 14, 10, 0));
    }


}
