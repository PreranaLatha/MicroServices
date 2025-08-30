package com.prerana.UserService.controller;

import com.prerana.UserService.Entity.User;
import com.prerana.UserService.service.UserService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;

	private Logger logger = LoggerFactory.getLogger(UserController.class);

	// Create user
	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user) {
		User savedUser = userService.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
	}

	// Get single user with Resilience4j RateLimiter
	@GetMapping("/{userId}")
	@RateLimiter(name = "userRateLimiter", fallbackMethod = "ratingHotelFallback")
	public ResponseEntity<User> getSingleUser(@PathVariable String userId) {
		logger.info("Get Single User Handler: UserController");
		User user = userService.getUser(userId);
		return ResponseEntity.ok(user);
	}

	// Fallback method for RateLimiter
	public ResponseEntity<User> ratingHotelFallback(String userId, Exception ex) {
		logger.error("Fallback executed because service is down: {}", ex.getMessage());

		User user = User.builder()
				.userId("141234")
				.email("dummy@gmail.com")
				.name("Dummy")
				.about("This user is created as a dummy because some service is down")
				.build();

		return new ResponseEntity<>(user, HttpStatus.BAD_REQUEST);
	}

	// Get all users
	@GetMapping
	public ResponseEntity<List<User>> getAllUser() {
		List<User> allUser = userService.getAllUser();
		return ResponseEntity.ok(allUser);
	}

	// Delete user
	@DeleteMapping("/{userId}")
	public ResponseEntity<String> deleteUser(@PathVariable String userId) {
		userService.deleteById(userId);
		return ResponseEntity.ok("User with id " + userId + " deleted successfully!");
	}
}
