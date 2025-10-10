package com.rentalmanagement.usercontroller;

import java.util.List;
import java.util.Optional;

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

import com.rentalmanagement.entity.User;
import com.rentalmanagement.service.UserService;


@RestController
@RequestMapping("register")
public class UserController {

	@Autowired
	private UserService userService;
	
	@PostMapping()
	public ResponseEntity<User> add(@RequestBody User user) {
		User addUser = userService.add(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(addUser);
	}
	
	@GetMapping
	public ResponseEntity<List<User>> getAll() {
		List<User> users =  userService.getAll();
		return ResponseEntity.ok(users);
		//return new ResponseEntity<List<User>>(users, HttpStatus.OK);
	}
	
	@GetMapping("/{emailId}")
	public ResponseEntity<User> byId(@PathVariable String emailId){
		Optional<User> byId =userService.findByEmailId(emailId);
		
		return ResponseEntity.ok(byId.get());
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<User> update(@PathVariable Long id ,@RequestBody User userDetails){
		User update= userService.update(id, userDetails);
		
		return ResponseEntity.ok(update);
	}
	
	@PutMapping("/{phoneNumber}")
	public ResponseEntity<User> byPhoneNumber(@PathVariable String phoneNumber){
		Optional<User> byPhone= userService.findByPhoneNumber(phoneNumber);
		return ResponseEntity.ok(byPhone.get());	
	}
	
	@PostMapping("/login")
	public ResponseEntity<User> login(@RequestParam String emailId, @RequestParam String password){
		User user = userService.login(emailId, password);
		return ResponseEntity.ok(user);
	}
 	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id){
		userService.delete(id);
		
		return ResponseEntity.ok("User deleted Successgully !");
		
	}
	
	
	
}
