//package AUTH_SERVICE.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import AUTH_SERVICE.dto.AuthResponse;
//import AUTH_SERVICE.dto.RegisterRequest;
//import AUTH_SERVICE.dto.UserDTO;
//import AUTH_SERVICE.entity.AuthUser;
//import AUTH_SERVICE.repository.AuthRepository;
//import AUTH_SERVICE.security.JwtUtil;
//
//@Service
//public class AuthService {
//
//    @Autowired
//    private AuthRepository authRepository;
//    
//    @Autowired
//    private UserFeignClient userFeignClient;
//
//    // Register User
////    public AuthUser register(AuthUser user){
////
////        // Email Validation
////        AuthUser existingUser =
////                authRepository.findByEmail(user.getEmail());
////
////        if(existingUser != null){
////            throw new RuntimeException("Email already exists");
////        }
////
////        return authRepository.save(user);
////    }
//    
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//    
//    public AuthUser register(RegisterRequest request){
//
//        // Email Validation
//        AuthUser existingUser =
//                authRepository.findByEmail(request.getEmail());
//
//        if(existingUser != null){
//            throw new RuntimeException("Email already exists");
//        }
//
//        // Create Auth User
//        AuthUser authUser = new AuthUser();
//
//        authUser.setUsername(request.getUsername());
//        authUser.setEmail(request.getEmail());
////        authUser.setPassword(request.getPassword());
//        authUser.setPassword(
//                passwordEncoder.encode(request.getPassword())
//        );
//        authUser.setRole(request.getRole());
//
//        // Save in AUTH DB
//        AuthUser savedUser = authRepository.save(authUser);
//
//        // Create UserDTO for USER-SERVICE
//        UserDTO userDTO = new UserDTO();
//
//        userDTO.setName(request.getName());
//        userDTO.setEmail(request.getEmail());
//        userDTO.setMobile(request.getMobile());
//
//        // Call USER-SERVICE
//        userFeignClient.createUser(userDTO);
//
//        return savedUser;
//    }
//    
////    public String login(String email, String password){
////
////        AuthUser user =
////                authRepository.findByEmail(email);
////
////        if(user == null){
////            throw new RuntimeException("Invalid Email");
////        }
////
////        if(!user.getPassword().equals(password)){
////            throw new RuntimeException("Invalid Password");
////        }
////
////        return JwtUtil.generateToken(user.getEmail());
////    }
//    
//   
//    
//    @Autowired
//    private AuthenticationManager authenticationManager;
//
//    public AuthResponse login(String email, String password) {
//
//        authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                        email,
//                        password
//                )
//        );
//
//        AuthUser user = authRepository.findByEmail(email);
//
//        String token = JwtUtil.generateToken(user.getEmail());
//
//        return new AuthResponse(
//                token,
//                user.getUsername(),
//                user.getEmail(),
//                user.getRole()
//        );
//    }
//    
//    
//}

package AUTH_SERVICE.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import AUTH_SERVICE.dto.AuthResponse;
import AUTH_SERVICE.dto.AuthUserDto;
import AUTH_SERVICE.dto.RegisterRequest;
import AUTH_SERVICE.dto.UserDTO;
import AUTH_SERVICE.entity.AuthUser;
import AUTH_SERVICE.repository.AuthRepository;
import AUTH_SERVICE.security.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService {

	@Autowired
	private AuthRepository authRepository;

	@Autowired
	private UserFeignClient userFeignClient;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	// REGISTER
	@Override
	public AuthUser register(RegisterRequest request) {

		AuthUser existingUser = authRepository.findByEmail(request.getEmail());

		if (existingUser != null) {
			throw new RuntimeException("Email already exists");
		}

		AuthUser authUser = new AuthUser();

		authUser.setUsername(request.getUsername());
		authUser.setEmail(request.getEmail());

		authUser.setPassword(passwordEncoder.encode(request.getPassword()));

		authUser.setRole(request.getRole());

		AuthUser savedUser = authRepository.save(authUser);

		// USER SERVICE CALL
		UserDTO userDTO = new UserDTO();

		userDTO.setUsername(request.getUsername());
		userDTO.setEmail(request.getEmail());
//        userDTO.setMobile(request.getMobile());
		System.out.println("username detected" + request.getUsername());
		System.out.println("request" +request.toString());
		userFeignClient.createUser(userDTO);

		return savedUser;
	}

	// LOGIN
	@Override
	public AuthResponse login(String email, String password) {

		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));

		AuthUser user = authRepository.findByEmail(email);

		String token = JwtUtil.generateToken(user.getEmail());

		return new AuthResponse(user.getId(), token, user.getUsername(), user.getEmail(), user.getRole());
	}
	
//	@Override
//	public List<AuthUserDto> getAllNormalUsers() {
//		return authRepository.findByRole("USER");
//	}

//	@Override
//	public List<AuthUserDto> getAllUsers() {
//		// TODO Auto-generated method stub
//		return authRepository.findByRole("USER");
//	}
	
	
	@Override
	public List<AuthUserDto> getAllUsers() {

	    List<AuthUser> users = authRepository.findByRole("USER");

	    return users.stream()
	            .map(user -> new AuthUserDto(
	                    user.getId(),
	                    user.getUsername(),
	                    user.getEmail(),
	                    user.getRole()
	            ))
	            .toList();
	}

	@Override
	public List<AuthUserDto> getAllNormalUsers() {
		// TODO Auto-generated method stub
		return null;
	}
}