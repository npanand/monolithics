package com.MicroService.JobApplication.Job.Service;

import com.MicroService.JobApplication.Job.Model.Job;

import java.util.List;

public interface JobServiceInterface {
    List<Job> findAll();
    void createJob(Job job);
    Job getJobById(Long id);
    Boolean deleteById(Long id);
    boolean UpdateJobById(Long id, Job job);
}
