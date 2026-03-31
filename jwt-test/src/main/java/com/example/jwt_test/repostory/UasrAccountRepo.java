package com.example.jwt_test.repostory;

import com.example.jwt_test.models.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UasrAccountRepo extends JpaRepository<UserAccount,Long> {

    Optional<UserAccount> findByemail(String email);
}
