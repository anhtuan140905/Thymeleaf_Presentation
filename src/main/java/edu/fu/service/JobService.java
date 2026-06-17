package edu.fu.service;

import edu.fu.dto.JobRequest;
import edu.fu.entities.Job;

import java.util.List;

public interface JobService {
    Job findById(Long id);

    List<Job> findAllJobs();

    List<Job> searchByTitle(String keyword);

    Job createJob(JobRequest job);

    Job updateJob(Long id, JobRequest job);

    void delete(Long id);
}
