package kr.hhplus.be.server.user.service;

import org.springframework.stereotype.Service;

import kr.hhplus.be.server.user.model.User;
import kr.hhplus.be.server.user.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    public User addPoint(Long userId, Long point) {
        User user = getUserById(userId);
        user.addPoint(point);
        return user;
    }

    public User subtractPoint(Long userId, Long point) {
        User user = getUserById(userId);
        user.subtractPoint(point);
        return user;
    }

    public User savUser(User user) {
        return userRepository.save(user);
    }
}