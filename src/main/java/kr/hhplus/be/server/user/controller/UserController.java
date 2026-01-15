package kr.hhplus.be.server.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import kr.hhplus.be.server.user.service.UserService;
import kr.hhplus.be.server.user.model.User;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Tag(name = "사용자 포인트 조회 API", description = "특정 ID로 사용자를 조회합니다.")
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @Tag(name = "사용자 포인트 충전 API", description = "사용자의 포인트를 충전합니다.")
    @PatchMapping("/{id}")
    public User updateUserPoint(@PathVariable Long id, @RequestParam("point") Long point) {
        User user = userService.addPoint(id, point);
        return userService.savUser(user);
    }

}