package com.example.jwt_test.service;

import com.example.jwt_test.models.UserAccount;
import com.example.jwt_test.repostory.UasrAccountRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
@Slf4j
@RequiredArgsConstructor
public class userDetilesService implements UserDetailsService {
    final private UasrAccountRepo userAccountRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        try{
            log.info("commence loadUserByUsername ");
            System.out.println("her: "+username );
            Optional<UserAccount> userAccount = userAccountRepo.findByemail(username);
            if(userAccount.isEmpty()){
                log.error("username not found");
                throw new UsernameNotFoundException(username);
            }
            UserAccount user = userAccount.get();
            return User.builder().username(user.getUsername()).password(user.getPassword()).roles(user.getRole()).build();
        }catch(Exception e){
            log.error(" error loadUserByUsername ");
            throw new UsernameNotFoundException(username);}
    }
    }

