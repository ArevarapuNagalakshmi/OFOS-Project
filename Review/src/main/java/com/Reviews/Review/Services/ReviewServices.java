package com.Reviews.Review.Services;

import com.Reviews.Review.Dto.ReviewDto;
import com.Reviews.Review.Entity.ReviewEntity;
import com.Reviews.Review.Repository.ReviewRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReviewServices {
    @Autowired
    private ReviewRepo reviewRepo;
    public ReviewDto saveReview(ReviewDto reviewDto){
        ReviewEntity reviewEntity=new ReviewEntity(
                reviewDto.getId(),
                reviewDto.getName(),
                reviewDto.getEmail(),
                reviewDto.getRating(),
                reviewDto.getComments()
        );
        ReviewEntity reviewEntity1=reviewRepo.save(reviewEntity);
        ReviewDto reviewDto1=new ReviewDto(
                reviewEntity1.getId(),
                reviewEntity1.getName(),
                reviewEntity1.getEmail(),
                reviewEntity1.getRating(),
                reviewEntity1.getComments()
        );
        return reviewDto1;
    }

    public ReviewDto getReview(Long id){
        ReviewEntity reviewEntity=reviewRepo.findByid(id);
        ReviewDto reviewDto=new ReviewDto(
                reviewEntity.getId(),
                reviewEntity.getName(),
                reviewEntity.getEmail(),
                reviewEntity.getRating(),
                reviewEntity.getComments()
        );
        return reviewDto;
    }
}