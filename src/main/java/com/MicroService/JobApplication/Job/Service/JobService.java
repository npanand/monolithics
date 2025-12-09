package com.MicroService.JobApplication.Job.Service;

import com.MicroService.JobApplication.Job.Model.Job;
import com.MicroService.JobApplication.Job.Repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService implements JobServiceInterface {
//    private List<Job> jobs = new ArrayList<>();
//    private Long nextId = 1L;

    public JobRepository jobRepository;
    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }
    @Override
    public List<Job> findAll() {
        return jobRepository.findAll();
    }

    @Override
    public void createJob(Job job) {
        //job.setId(nextId++);
        //jobs.add(job);
        jobRepository.save(job);

    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id).orElse(null);

//        for(Job job:jobs){
//            if(job.getId().equals(id)){
//                return job;
//            }
//        }
//        return new Job(1L,"test Job","testingJob","1000","1000","madu");
    }

    @Override
    public Boolean deleteById(Long id) {
        try{
            jobRepository.deleteById(id);
            return true;
        }
        catch (Exception ex){
            return false;
        }
//        for(Job job:jobs){
//            if(job.getId().equals(id)){
//                jobs.remove(job);
//                return true;
//            }
//        }
//        return false;
    }

    public boolean UpdateJobById(Long id, Job updatedJob) {
        Optional<Job> optionalJob  = jobRepository.findById(id);
        if (optionalJob.isPresent()) {
            Job existingJob = optionalJob.get();
            existingJob.setTitle(updatedJob.getTitle());
            existingJob.setDescription(updatedJob.getDescription());
            existingJob.setLocation(updatedJob.getLocation());
            existingJob.setMinSalary(updatedJob.getMinSalary());
            existingJob.setMaxSalary(updatedJob.getMaxSalary());

            jobRepository.save(existingJob); // Save changes
            return true;
        }
        return false;
    }
}
