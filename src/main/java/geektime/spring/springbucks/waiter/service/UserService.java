package geektime.spring.springbucks.waiter.service;

import geektime.spring.springbucks.waiter.model.User;
import geektime.spring.springbucks.waiter.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            log.warn("User not found: {}", username);
            return null;
        }
        if (!user.getPassword().equals(password)) {
            log.warn("Invalid password for user: {}", username);
            return null;
        }
        log.info("User logged in: {}", username);
        return user;
    }
}
