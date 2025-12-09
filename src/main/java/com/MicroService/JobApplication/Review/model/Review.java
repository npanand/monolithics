package com.MicroService.JobApplication.Review.model;


import com.MicroService.JobApplication.Company.Model.Company;
import com.fasterxml.jackson.annotation.JsonIgnore;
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
public class Review {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Title is needed")
    private String title;

    @NotBlank(message = "Description is needed")
    private String description;

    @NotBlank(message = "Rating is needed")
    @Max(1000)
    @Min(2000)
    private double rating;

    @JsonIgnore
    @ManyToOne
    private Company company;
}
