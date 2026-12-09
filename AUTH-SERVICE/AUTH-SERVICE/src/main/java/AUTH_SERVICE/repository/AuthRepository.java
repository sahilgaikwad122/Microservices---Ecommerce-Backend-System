package AUTH_SERVICE.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import AUTH_SERVICE.dto.AuthUserDto;
import AUTH_SERVICE.entity.AuthUser;

public interface AuthRepository extends JpaRepository<AuthUser, Long>{

    AuthUser findByEmail(String email);
    
//    authRepository.findAll();
    List<AuthUser> findByRole(String role);

}