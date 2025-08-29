package com.embarkx.reviewms.service;

import java.util.List;

import com.embarkx.reviewms.entity.Review;


public interface ReviewService {
	
	List<Review> getAllReviewsByCompanyId(Long companyId);

	boolean addReview(Long companyId, Review review);

	Review getReview(Long reviewId);

	void updateReview(Long companyId, Review review);


	boolean deleteReview(Long reviewId);


}

