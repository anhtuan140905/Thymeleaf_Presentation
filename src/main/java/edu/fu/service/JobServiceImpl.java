package edu.fu.service;

import edu.fu.dao.DepartmentDao;
import edu.fu.dao.JobDao;
import edu.fu.dto.JobRequest;
import edu.fu.entities.Department;
import edu.fu.entities.Job;
import edu.fu.entities.JobStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.time.Instant;
import java.util.List;

@Service("jobService")
@Transactional
public class JobServiceImpl implements JobService {
    private JobDao jobDao;  // DI
    private DepartmentDao departmentDao;
    @Autowired
    public JobServiceImpl(JobDao jobDao,  DepartmentDao departmentDao) {
        this.jobDao = jobDao;
        this.departmentDao = departmentDao;
    }

    @Override
    public Job findById(Long id) {
        // Validate, rule?

        if (id == null) {
            throw new IllegalArgumentException("Job id is null");
        }

        return jobDao.findById(id);
    }

    @Override
    @Transactional
    public Job createJob(JobRequest job) {
        return jobDao.createJob(fromDto(job));
    }


    @Override
    @Transactional
    public List<Job> findAllJobs() {
        return  jobDao.findAllJobs();
    }

    @Override
    public void delete(Long id) {
        Job job = jobDao.findById(id);
        jobDao.delete(job);
    }


    private Job fromDto(JobRequest job) {
        Job j = new Job();
        j.setTitle(job.getTitle());
        j.setDescription(job.getDescription());
        j.setStatus("OPEN");
        j.setUtmMedium(job.getUtmMedium());
        j.setUtmSource(job.getUtmSource());
        j.setLocation(job.getLocation());
        j.setDeadline(job.getDeadline());
        j.setMinSalary(job.getMinSalary());
        j.setMaxSalary(job.getMaxSalary());
        return j;
    }

    @Override
    @Transactional
    public List<Job> searchByTitle(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return jobDao.findAllJobs();
        }
        return jobDao.findByTitle(keyword);
    }

    @Override
    @Transactional
    public Job updateJob(Long id, JobRequest jobRequest) {
        Job job = jobDao.findById(id);
        if (job == null) {
            throw new IllegalArgumentException("Job id " + id + " not found");
        }
        job.setTitle(jobRequest.getTitle());
        job.setDescription(jobRequest.getDescription());
        job.setLocation(jobRequest.getLocation());
        job.setMinSalary(jobRequest.getMinSalary());
        job.setMaxSalary(jobRequest.getMaxSalary());
        job.setStatus(jobRequest.getStatus());
        job.setDeadline(jobRequest.getDeadline());
        job.setUtmSource(jobRequest.getUtmSource());
        job.setUtmMedium(jobRequest.getUtmMedium());

        if (jobRequest.getDepartmentId() != null) {
            Department dept = departmentDao.findById(jobRequest.getDepartmentId());
            job.setDepartment(dept);
        }
        return jobDao.update(job);
    }
}
