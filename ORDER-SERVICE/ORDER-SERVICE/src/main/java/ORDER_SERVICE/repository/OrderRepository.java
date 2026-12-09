package ORDER_SERVICE.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import ORDER_SERVICE.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

//	List<Order> findByUserEmail(String email);

	List<Order> findByUserEmail(String email);
}
