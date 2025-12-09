package com.MicroService.JobApplication.Review.controller;

import com.MicroService.JobApplication.Review.model.Review;
import com.MicroService.JobApplication.Review.service.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Company/{CompanyId}")
public class ReviewController {

    private ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }
    @GetMapping("/Reviews")
    public ResponseEntity<List<Review>> getAllReview(@PathVariable Long CompanyId){
        return new ResponseEntity<>(reviewService.getAllReviews(CompanyId), HttpStatus.OK);
    }

    @PostMapping("/Reviews")
    public ResponseEntity<String> addReview(@PathVariable Long CompanyId,@RequestBody Review review) {
        boolean added = reviewService.addReview(CompanyId, review);
        if (added) {
            return new ResponseEntity<>("Review Added SuccessFully", HttpStatus.OK);
        }
        return new ResponseEntity<>("Review Not added",HttpStatus.NOT_FOUND);
    }

    @GetMapping("/reviews/{reviewId}")
    public ResponseEntity<Review> getReviews(@PathVariable Long CompanyId,@PathVariable Long reviewId){
        return new ResponseEntity<>(reviewService.getReview(CompanyId,reviewId),HttpStatus.OK);
    }

    @PutMapping("/reviews/{reviewId}")
    public ResponseEntity<String> updateReview(@PathVariable Long CompanyId,@PathVariable Long reviewId, @RequestBody Review review){
        boolean isReviewUpdated = reviewService.updateReview(CompanyId,reviewId,review);
        if(isReviewUpdated){
            return  new ResponseEntity<>("Review updated succesffully",HttpStatus.OK);
        }
        return new ResponseEntity<>("Review not Updated Succesffully",HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<String> deleteReview(@PathVariable Long CompanyId,@PathVariable Long reviewId){
        boolean isReviewDeleted = reviewService.deleteReview(CompanyId,reviewId);
        if(isReviewDeleted){
            return new ResponseEntity<>("Review Deleted Succesfully",HttpStatus.OK);
        }
        return new ResponseEntity<>("Review doesnot deleted",HttpStatus.NOT_FOUND);
    }
}
