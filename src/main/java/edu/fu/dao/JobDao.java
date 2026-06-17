package edu.fu.dao;

import edu.fu.entities.Job;

import java.util.List;

public interface JobDao {
    List<Job> findAllJobs();
    Job findById(Long id);
    List<Job> findByTitle(String keyword);
    Job createJob(Job job);
    Job update(Job job);
    void delete(Job job);
}
