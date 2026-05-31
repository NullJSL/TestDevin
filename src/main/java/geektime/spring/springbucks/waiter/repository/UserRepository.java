package geektime.spring.springbucks.waiter.repository;

import geektime.spring.springbucks.waiter.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
