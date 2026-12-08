package com.example.BankingApplicationFSD.service;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.example.BankingApplicationFSD.dto.UserResponseDTO;
import com.example.BankingApplicationFSD.entity.User;
import com.example.BankingApplicationFSD.repository.UserRepository;

@Service
public class UserService {
	

	private  final  UserRepository userRepository;
	
	private final PasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder) {
		this.userRepository=userRepository;
		this.passwordEncoder=passwordEncoder;
	}
	
	public User saveUser(User user) {
	    user.setRole("USER");
	    user.setPassword(passwordEncoder.encode(user.getPassword()));
	    return userRepository.save(user);
	}
	
	public List<User> getAllUsers(){
		return userRepository.findAll();
	}
	
	
	public User getUserById(int id, String email) {

	    User user = userRepository.findById(id)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "User not found"));

	    if (!user.getEmail().equals(email)) {
	        throw new ResponseStatusException(
	                HttpStatus.FORBIDDEN,
	                "You cannot access this user's details");
	    }

	    return user;
	}
	
	public User updateUser(int id, User user, String email) {

	    User existingUser = userRepository.findById(id)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "User not found"));

	    if (!existingUser.getEmail().equals(email)) {
	        throw new ResponseStatusException(
	                HttpStatus.FORBIDDEN,
	                "You cannot update this user's details");
	    }

	    existingUser.setName(user.getName());
	    existingUser.setEmail(user.getEmail());

	    if (user.getPassword() != null && !user.getPassword().isBlank()) {
	        existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
	    }

	    return userRepository.save(existingUser);
	}
	
	public void deleteUser(int id) {
		userRepository.deleteById(id);
	}
	
	public UserResponseDTO convertToDTO(User user) {
		return new UserResponseDTO(
				user.getId(),
				user.getName(),
				user.getEmail()
				);
	}
	
	
}
