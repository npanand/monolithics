package com.MicroService.JobApplication.Company.Model;

import com.MicroService.JobApplication.Job.Model.Job;
import com.MicroService.JobApplication.Review.model.Review;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.tomcat.Jar;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "name cannot be empty")

    private String name;

    @NotBlank(message = "description cannot be empty")
    @Min(100)
    private String description;

    @OneToMany(mappedBy = "company")
    @JsonManagedReference
    private List<Job> jobs;

    @OneToMany(mappedBy = "company")
    private List<Review> reviews;
}
