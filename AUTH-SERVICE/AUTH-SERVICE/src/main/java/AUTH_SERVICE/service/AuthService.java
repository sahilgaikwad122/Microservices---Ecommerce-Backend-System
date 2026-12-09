package AUTH_SERVICE.service;

import java.util.List;

import AUTH_SERVICE.dto.AuthResponse;
import AUTH_SERVICE.dto.AuthUserDto;
import AUTH_SERVICE.dto.RegisterRequest;
import AUTH_SERVICE.entity.AuthUser;

public interface AuthService {

	  AuthUser register(RegisterRequest request);

	    AuthResponse login(String email, String password);

	    List<AuthUserDto> getAllUsers();

		List<AuthUserDto> getAllNormalUsers();
	
}
