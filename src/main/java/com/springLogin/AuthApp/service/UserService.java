package com.springLogin.AuthApp.service;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.springLogin.AuthApp.entity.User;
import com.springLogin.AuthApp.repository.UserRepo;

@Service
public class UserService {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	public String register(User user) {
		
		if(user.getEmail() == null || user.getPassword() == null ) {
			return "Email or Password cannot be null";
		}
		Optional<User> existingUser = userRepo.findByEmail(user.getEmail());
		if(existingUser.isPresent()) {
			return "Email Already Registered";
		}
	    String encryptedPassword = passwordEncoder.encode(user.getPassword());
	    user.setPassword(encryptedPassword);
	    
	    userRepo.save(user);
	    return "user Registered Successfully";
	}
	
	public String login(String email , String password) {
		Optional<User> user = userRepo.findByEmail(email);
		if(user.isEmpty()) {
			return "user not found";
		}
		boolean passwordMatch = passwordEncoder.matches(password, user.get().getPassword());
		
		return passwordMatch ? "Login Successful" : "Invalid password";
	}
	
}

