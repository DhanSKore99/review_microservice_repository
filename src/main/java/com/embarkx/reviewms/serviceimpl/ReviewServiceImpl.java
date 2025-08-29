package com.embarkx.reviewms.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.embarkx.reviewms.entity.Review;
import com.embarkx.reviewms.repository.ReviewRepository;
import com.embarkx.reviewms.service.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {
	@Autowired
	ReviewRepository reviewRepo;

	@Override
	public List<Review> getAllReviewsByCompanyId(Long companyId) {
		List<Review> reviews = reviewRepo.findByCompanyId(companyId);
		return reviews;
	}

	@Override
	public boolean addReview(Long companyId, Review review) {
		if (companyId != null && review != null) {
			review.setCompanyId(companyId);
			reviewRepo.save(review);
			return true;
		} else {
			return false;
		}

	}

	@Override
	public Review getReview(Long reviewId) {
		Review reviews = reviewRepo.findById(reviewId).orElse(null);

		return reviews;
	}

	@Override
	public void updateReview(Long reviewId, Review review) {
		Review reviewToBepdated = reviewRepo.findById(reviewId).orElse(null);

		if (reviewToBepdated != null) {
			// reviewToBepdated.setCompany(review.getCompany());
			reviewToBepdated.setTitle(review.getTitle());
			reviewToBepdated.setDescription(review.getDescription());
			reviewToBepdated.setRating(review.getRating());
			reviewRepo.save(reviewToBepdated);
		}

	}

	@Override
	public boolean deleteReview(Long reviewId) {
		Review review = reviewRepo.findById(reviewId).orElse(null);
		if (review != null) {
			reviewRepo.delete(review);
			return true;
		}
		return false;
	}

}
