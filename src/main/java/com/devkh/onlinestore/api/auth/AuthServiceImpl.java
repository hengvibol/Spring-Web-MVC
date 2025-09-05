package com.devkh.onlinestore.api.auth;

import com.devkh.onlinestore.api.auth.web.LoginDto;
import com.devkh.onlinestore.api.auth.web.RegisterDto;
import com.devkh.onlinestore.api.auth.web.VerifiedDto;
import com.devkh.onlinestore.api.user.User;
import com.devkh.onlinestore.api.user.UserService;
import com.devkh.onlinestore.api.user.web.NewUserDto;
import com.devkh.onlinestore.util.RandomUtil;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserService userService;
    private final AuthMapper authMapper;
    private final AuthRepository authRepository;
    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String adminMail;

    @Transactional
    @Override
    public void register(RegisterDto registerDto) {
        NewUserDto createUserDto = authMapper.mapRegisterDtoToCreateUserDto(registerDto);
        userService.createNew(createUserDto);

        String verifiedCode = RandomUtil.generateCode();

        // Store verifiedCode in Database
        authRepository.updateVerifiedCode(registerDto.username(), verifiedCode);

        // Send verifiedCode via email
        MimeMessage mimeMailMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMailMessage);
        try {
            helper.setTo(createUserDto.email());
            helper.setFrom(adminMail);
            helper.setSubject("Online Store - Email Verification");
            helper.setText(String.format("<h1>Your verified code: %s</h1>", verifiedCode), true);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
        javaMailSender.send(mimeMailMessage);
    }

    @Override
    public void verify(VerifiedDto verifiedDto) {
        User verifiedUser =
                authRepository.findByEmailAndVerifiedCodeAndIsDeletedFalse(verifiedDto.email(),
                                verifiedDto.verifiedCode())
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Verify email has been failed"
                        ));
        verifiedUser.setIsVerified(true);
        verifiedUser.setVerifiedCode(null);

        authRepository.save(verifiedUser);
    }

    @Override
    public void login(LoginDto loginDto) {

    }
}
