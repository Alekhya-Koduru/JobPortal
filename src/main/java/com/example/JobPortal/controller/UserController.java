package com.example.JobPortal.controller;
import com.example.JobPortal.dto.UserDTO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.example.JobPortal.dto.LoginDTO;
import com.example.JobPortal.entity.User;
import com.example.JobPortal.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;
import com.example.JobPortal.dto.LoginResponseDTO;
import com.example.JobPortal.service.JwtService;
@RestController
@RequestMapping("/users")
public class UserController {
	 private UserService userService;
	 private JwtService jwtService;
	 public UserController(
		        UserService userService,
		        JwtService jwtService) {

		    this.userService = userService;
		    this.jwtService = jwtService;
		}

	    @PostMapping("/register")
	    public UserDTO registerUser(@Valid @RequestBody User user) {

	        User savedUser = userService.registerUser(user);

	        return userService.convertToDTO(savedUser);
	    }
	    @PostMapping("/login")
	    public LoginResponseDTO loginUser(@RequestBody LoginDTO loginDTO) {

	        User user = userService.loginUser(loginDTO);

	        if (user == null) {
	            return null;
	        }

	        UserDTO userDTO = userService.convertToDTO(user);

	        String token = jwtService.generateToken(user.getEmail());

	        return new LoginResponseDTO(userDTO, token);
	    }
	    @PutMapping("/reset-password")
	    public String resetPassword(@RequestBody LoginDTO loginDTO) {

	        User user = userService.resetPassword(
	                loginDTO.getEmail(),
	                loginDTO.getPassword()
	        );

	        if (user == null) {
	            return "User not found";
	        }

	        return "Password reset successfully";
	    }
	    @GetMapping
	    public List<UserDTO> getAllUsers() {

	        return userService.getAllUsers()
	                .stream()
	                .map(userService::convertToDTO)
	                .toList();
	    }
	    @GetMapping("/{id}")
	    public UserDTO getUserById(@PathVariable int id) {

	        User user = userService.getUserById(id);

	        if (user == null) {
	            return null;
	        }

	        return userService.convertToDTO(user);
	    }
	    @PutMapping("/{id}")
	    public User updateUser(@PathVariable int id, @RequestBody User user) {
	        return userService.updateUser(id, user);
	    }
	    @DeleteMapping("/{id}")
	    public String deleteUser(@PathVariable int id) {
	        userService.deleteUser(id);
	        return "User deleted successfully";
	    }
}
