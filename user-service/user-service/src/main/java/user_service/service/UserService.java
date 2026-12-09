package user_service.service;

import java.util.List;

import user_service.entity.User;

public interface UserService {
	
	User createUser(User user); 
		
	List<User>getAllUsers();
	User getUserById(Long id);
	void  deleteUser(Long id);
//	User getUserByEmail(String email);

	User findByEmail(String email);
}
