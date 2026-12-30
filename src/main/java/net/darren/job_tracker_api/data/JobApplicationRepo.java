package net.darren.job_tracker_api.data;

import net.darren.job_tracker_api.model.JobApplication;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobApplicationRepo extends CrudRepository<JobApplication, Long> {


}
