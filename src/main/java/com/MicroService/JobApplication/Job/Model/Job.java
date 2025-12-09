package com.MicroService.JobApplication.Job.Model;

import com.MicroService.JobApplication.Company.Model.Company;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Job Name is needed")
    private String title;
    @NotBlank(message = "Job description needed")
    @Min(20)
    @Max((1000))
    private String description;
    @Min(100)
    @Max(1900)
    private String minSalary;
    @Min(200)
    @Max(2900)
    private String maxSalary;
    @NotBlank(message = "Location is needed")
    private String location;
    @ManyToOne
    @JsonBackReference
    private Company company;
}
