package com.embarkx.reviewms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.embarkx.reviewms.entity.Review;
import com.embarkx.reviewms.service.ReviewService;


@RestController
@RequestMapping("/reviews")
public class ReviewController {

	@Autowired
	ReviewService reviewService;
	/*
	 * @Autowired CompanyService companyService;
	 */

	@GetMapping("/getAllReviews")
	public ResponseEntity<List<Review>> findReviewsByCompanyId(@RequestParam Long companyId) {

		List<Review> reviews = reviewService.getAllReviewsByCompanyId(companyId);
		return new ResponseEntity<List<Review>>(reviews, HttpStatus.OK);
	}

	@PostMapping("/postReview")
	public ResponseEntity<String> addReviewByCompanyId(@RequestParam Long companyId, @RequestBody Review review) {
		System.out.println("1) Entered inside review controller..");
		/*
		 * Company company = companyService.findCompanyById(companyId);
		 * System.out.println("2) finding company by id:" + companyId);
		 * 
		 * if(company.getId().equals(companyId)) {
		 * System.out.println("3) found company by id:" + companyId);
		 * System.out.println("4) calling reviewService method");
		 */
		boolean reviewSaved = reviewService.addReview(companyId, review);
		if (reviewSaved) {
			return new ResponseEntity<String>("8)Review added to the company: ", HttpStatus.OK);
		}
		return new ResponseEntity<String>("8)Review not saved ", 
				HttpStatus.NOT_FOUND);

		/*
		 * }else { return new ResponseEntity<String>("9) Company did not found by id: ",
		 * HttpStatus.NOT_FOUND); }
		 */

	}
	
	@GetMapping("/getReviewById/{reviewId}")
	public ResponseEntity<Review> getReview(@PathVariable Long reviewId){
		Review review =reviewService.getReview(reviewId);
		return new ResponseEntity<Review>(review, HttpStatus.OK);
	}

	@PutMapping("/updateReviewById/{reviewId}")
	public ResponseEntity<String> updateReview(@PathVariable Long reviewId,
											   @RequestBody Review review){
		reviewService.updateReview(reviewId,review);
		return new ResponseEntity<String>("Review Updated Successfully", HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteReviewById/{reviewId}")
	public ResponseEntity<String> deleteReview(@PathVariable Long reviewId,@PathVariable Long companyId){
		boolean isDeleted = reviewService.deleteReview(reviewId);
		if(isDeleted) {
			return new ResponseEntity<String>("review deleted", HttpStatus.OK);
		}else {
			return new ResponseEntity<String>("review is not found", HttpStatus.NOT_FOUND);
		}
	}
}

