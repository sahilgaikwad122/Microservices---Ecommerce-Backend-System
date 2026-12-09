package user_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import user_service.entity.User;
import user_service.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	UserRepository UserRepository;
	
	@Override
	public User createUser(User user) {

	    if(UserRepository.existsByEmail(user.getEmail())) {
	        throw new RuntimeException("User already exists");
	    }

	    return UserRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return UserRepository.findAll();
	}

	@Override
	public User getUserById(Long id) {
		// TODO Auto-generated method stub
		return UserRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
	}

	@Override
	public void deleteUser(Long id) {

	    if (!UserRepository.existsById(id)) {
	        throw new RuntimeException("User Not Found");
	    }

	    UserRepository.deleteById(id);
	}

	@Override
	public User findByEmail(String email) {

	    User user = UserRepository.findByEmail(email);

	    if(user == null) {
	        throw new RuntimeException("User not found");
	    }

	    return user;
	}

}
