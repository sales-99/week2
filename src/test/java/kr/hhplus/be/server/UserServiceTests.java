package kr.hhplus.be.server;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import kr.hhplus.be.server.user.model.User;
import kr.hhplus.be.server.user.repository.UserRepository;
import kr.hhplus.be.server.user.service.UserService;

@ExtendWith(MockitoExtension.class)
public class UserServiceTests {
    @Mock
    private UserRepository userRepository;
    
    @InjectMocks
    private UserService userService; 


    // 사용자 아이디 조회 테스트 - 성공
    @Test
    public void givenUserId_whenGetUserById_thenReturnUser() {
        // GIVEN
        Long userId = 1L;
        User user = new User("TestUser", 1000L);
        user.setId(userId);

        // WHEN
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // THEN
        User foundUser = userService.getUserById(userId);

        verify(userRepository, times(1)).findById(userId);

        assertNotNull(foundUser);
        assertEquals(userId, foundUser.getId());
    }

    // 사용자 아이디 조회 테스트 - 실패
    @Test
    public void givenUserId_whenGetUserById_thenReturnError() {
        // GIVEN
        Long wrongUserId = 2L;

        // WHEN
        when(userRepository.findById(wrongUserId)).thenReturn(Optional.empty());

        // THEN
        assertThrows(IllegalArgumentException.class, () -> {
            userService.getUserById(wrongUserId);
        });
    }


    // 포인트 추가 테스트 - 성공
    @Test
    public void givenUser_whenAddPoint_thenReturnUser() {
        // GIVEN
        Long userId = 1L;
        Long initialPoint = 500L;
        Long addedPoint = 100L;
        
        // User 클래스에 적절한 생성자나 Setter가 있다고 가정
        User user = new User("TestUser", initialPoint); 
        user.setId(userId);

        // WHEN
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // THEN
        User updatedUser = userService.addPoint(userId, addedPoint);
        assertEquals(initialPoint + addedPoint, updatedUser.getPoint());
    }

    // 포인트 추가 테스트 - 실패
    @Test
    void givenUser_whenAddPoint_thenReturnError() {
        // GIVEN
        Long userId = 1L;
        Long initialPoint = 500L;
        Long deductedPoint = -600L; // 잔액 부족을 유발

        User user = new User("TestUser", initialPoint);
        user.setId(userId);

        // WHEN
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // THEN
        assertThrows(IllegalArgumentException.class, () -> {
            userService.addPoint(userId, deductedPoint);
        });
    }

    @Test
    void givenUser_whenSubtractPoint_thenReturnUser() {
        // GIVEN
        Long userId = 1L;
        Long initialPoint = 500L;
        Long deductedPoint = 200L;

        User user = new User("TestUser", initialPoint);
        user.setId(userId);

        // WHEN
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // THEN
        User updatedUser = userService.subtractPoint(userId, deductedPoint);
        assertEquals(initialPoint - deductedPoint, updatedUser.getPoint());
    }

    @Test
    void givenUser_whenSubtractPoint_thenReturnError() {
        // GIVEN
        Long userId = 1L;
        Long initialPoint = 500L;
        Long deductedPoint = 600L; // 잔액 부족을 유발

        User user = new User("TestUser", initialPoint);
        user.setId(userId);

        // WHEN
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // THEN
        assertThrows(IllegalArgumentException.class, () -> {
            userService.subtractPoint(userId, deductedPoint);
        });
    }
}