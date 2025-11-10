package com.Reviews.Review.Controller;

import com.Reviews.Review.Dto.ReviewDto;
import com.Reviews.Review.Services.ReviewServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/review")
public class ReviewController {
    @Autowired
    private ReviewServices reviewServices;

    @PostMapping("/savereview")
    public ResponseEntity<ReviewDto>saveReview(@RequestBody ReviewDto reviewDto){
        ReviewDto reviewDto1=reviewServices.saveReview(reviewDto);
        return new ResponseEntity<>(reviewDto1, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ReviewDto>getReview(@PathVariable Long id){
        ReviewDto reviewDto=reviewServices.getReview(id);
        return new ResponseEntity<>(reviewDto,HttpStatus.OK);
    }
}
