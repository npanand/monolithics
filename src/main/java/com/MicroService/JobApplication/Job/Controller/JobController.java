package com.MicroService.JobApplication.Job.Controller;

import com.MicroService.JobApplication.Company.Model.Company;
import com.MicroService.JobApplication.Job.Model.Job;
import com.MicroService.JobApplication.Job.Service.JobService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private JobService jobService;

    public JobController(JobService jobService){
        this.jobService=jobService;
    }

    @GetMapping("/")
    public ResponseEntity<List<Job>> findAll(){
        return ResponseEntity.ok(jobService.findAll());

    }

    @PostMapping("/")
    public ResponseEntity<String> createJob(@RequestBody Job job){
        jobService.createJob(job);
        Company c = job.getCompany();
        return  new ResponseEntity<>("Successfully added",HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Job> getJobsById(@PathVariable Long id){
        Job job = jobService.getJobById(id);
        if(job!=null){
            return  new ResponseEntity<>(job,HttpStatus.OK);
        }
        return new ResponseEntity<>(job,HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id){
        boolean deleted = jobService.deleteById(id);
        if(deleted){
            return  new ResponseEntity<>("SuccessFuly Deleted",HttpStatus.OK);
        }
        return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateJob(@PathVariable Long id,@RequestBody Job job){
        boolean updated = jobService.UpdateJobById(id,job);
        if(updated){
            return  new ResponseEntity<>("SuccessFully updated",HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
