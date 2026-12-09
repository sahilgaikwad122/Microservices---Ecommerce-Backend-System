package AUTH_SERVICE.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import AUTH_SERVICE.dto.AuthResponse;
import AUTH_SERVICE.dto.AuthUserDto;
import AUTH_SERVICE.dto.LoginRequest;
import AUTH_SERVICE.dto.RegisterRequest;
import AUTH_SERVICE.entity.AuthUser;
import AUTH_SERVICE.repository.AuthRepository;
import AUTH_SERVICE.service.AuthServiceImpl;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AuthServiceImpl authService;
	
	@Autowired
	AuthRepository authRepository;

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody RegisterRequest request) {

		try {

			return ResponseEntity.ok(authService.register(request));

		} catch (RuntimeException e) {

			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}


	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest request) {

		try {

			AuthResponse response = authService.login(request.getEmail(), request.getPassword());

			return ResponseEntity.ok(response);

		} catch (RuntimeException e) {

			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
//	@GetMapping("/getAllUsers")
//	public List<AuthUser> getAllNormalUsers() {
//	    return authService.getAllNormalUsers();
//	}
	
	@GetMapping("/getAllUsers")
	public List<AuthUserDto> getAllNormalUsers() {
	    return authService.getAllUsers();
	}
	
	
	
}