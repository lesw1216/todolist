package com.sw.todo_list.api.auth;

import com.sw.todo_list.api.comm.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Duration;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final EmailService emailService;
    private final StringRedisTemplate redisTemplate;

    private static final int NUMBER_BOUND = 1000000;
    private static final String SUBJECT = "[SandBox] 안녕하세요. 요청하신 인증번호를 보내드립니다.";

    public void sendAuthCode(String email) {
        String authCode = generateAuthCode();
        saveAuthCode(authCode, email);

        emailService.sendToMail(email, SUBJECT, createAuthCodeView(authCode));
    }

    /**
     * 인증 번호를 생성한다.
     * @return <code>AuthCode</code> - 문자열 타입의 인증번호를 담은 객체
     */
    private String generateAuthCode() {
        SecureRandom secureRandom = new SecureRandom();
        int randomCode = secureRandom.nextInt(NUMBER_BOUND);

        return String.format("%06d", randomCode);
    }

    private void saveAuthCode(String authCode, String email) {
        redisTemplate.opsForValue().set(email, authCode, Duration.ofMinutes(10));
    }

    private String createAuthCodeView(String authCode) {
        String rawView = """
                <html>
                    <head>
                    </head>
                <body>
                    <p>
                        안녕하세요.<br>
                        저희 <b>SandBox</b>를 이용해 주셔서 감사합니다.<br>
                        요청하신 인증 번호를 보내드립니다.
                    </p>
                <strong style="font-size:40px">
                    %s
                </strong>
                    <p>
                        위의 인증번호 6자리를 인증번호 입력창에 입력해주세요.<br>
                        <font size=1><b>개인정보 보호를 위해서 인증번호는 5분간 유지됩니다.</b></font>
                    </p>
                </body>
                </html>
               """;

        return String.format(rawView, authCode);
    }

}
