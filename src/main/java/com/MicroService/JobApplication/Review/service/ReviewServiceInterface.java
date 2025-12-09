package com.MicroService.JobApplication.Review.service;

import com.MicroService.JobApplication.Review.model.Review;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;
public interface ReviewServiceInterface {
    List<Review> getAllReviews(Long CompanyId);
    boolean addReview(Long companyId,Review review);
    Review getReview(Long companyId,Long reviewId);
    boolean updateReview( Long companyId,  Long reviewId,  Review review);
    boolean deleteReview(Long companyId,Long reviewId);
}
