package com.sw.todo_list.api.user.application;

import com.sw.todo_list.api.auth.AuthService;
import com.sw.todo_list.api.user.UserRoleType;
import com.sw.todo_list.api.user.UserStatusType;
import com.sw.todo_list.api.user.dto.NewUser;
import com.sw.todo_list.api.user.entity.UserRole;
import com.sw.todo_list.api.user.entity.UserStatus;
import com.sw.todo_list.api.user.entity.Users;
import com.sw.todo_list.api.user.infrastructure.UserRepository;
import com.sw.todo_list.api.user.infrastructure.UserRoleRepository;
import com.sw.todo_list.api.user.infrastructure.UserStatusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserStatusRepository userStatusRepository;
    private final UserRoleRepository userRoleRepository;

    private final PasswordService passwordService;
    private final AuthService authService;

    /*
    * 회원 가입을 한다.
    *
    * 이메일 중복 체크
    * 비밀번호 암호화
    * 인증번호 이메일로 전송
    *
    * */
    @Transactional
    public void registerUser(NewUser newUser) {

        // 비밀번호 암호화
        String encryptedPassword = passwordService.encryptPassword(newUser.getPassword());

        // 회원가입 유저 정보 생성
        UserStatus userStatus = userStatusRepository.findByCode(UserStatusType.PENDING);
        UserRole userRole = userRoleRepository.findByCode(UserRoleType.USER);
        Users user = Users.builder()
                .email(newUser.getEmail())
                .password(encryptedPassword)
                .nickname(newUser.getNickname())
                .status(userStatus)
                .role(userRole)
                .build();
        userRepository.save(user);

        authService.sendAuthCode(newUser.getEmail());
    }
}
