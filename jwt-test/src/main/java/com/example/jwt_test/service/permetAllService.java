package com.example.jwt_test.service;

import com.example.jwt_test.CustomErrour.CustomError;
import com.example.jwt_test.DTO.Login;
import com.example.jwt_test.DTO.Sinup;
import com.example.jwt_test.config.JwtHelper;
import com.example.jwt_test.models.UserAccount;
import com.example.jwt_test.repostory.UasrAccountRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
@Service
@RequiredArgsConstructor
@Slf4j
public class permetAllService {
    final private PasswordEncoder passwordEncoder;
    final private UasrAccountRepo userAccountRepo;
    final private JwtHelper jwtHelper;
    final private AuthenticationManager authenticationManager;

    public String login(Login login) {
        try {
            log.info("commence login  ");
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(login.email(), login.password())
            );
            UserAccount account = userAccountRepo.findByemail(login.email()).get();
            Map<String, Object> map = new HashMap<>();
            map.put("user_id", account.getId());

            return jwtHelper.generateToken(map , account);
        }catch(Exception e){
            log.error("login error");
            throw CustomError.Custom(e.getMessage(), 403);
        }
    }

    @Transactional
    public void sinup(Sinup sinup){
        try {
            log.info("commence sinup  ");
            UserAccount account = new UserAccount().builder()
                    .firstName(sinup.firstName())
                    .lastName(sinup.lastName())
                    .phoneNumber(sinup.phoneNumber())
                    .email(sinup.email())
                    .password(passwordEncoder.encode(sinup.password()))
                    .role("USER")
                    .build();
            userAccountRepo.save(account);

        }catch(Exception e){
            log.error("sinup error");
            throw CustomError.Custom(e.getMessage(), 403);
        }
    }
}
