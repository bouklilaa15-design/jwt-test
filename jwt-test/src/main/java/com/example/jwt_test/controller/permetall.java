package com.example.jwt_test.controller;

import com.example.jwt_test.CustomErrour.GlobalResponce;
import com.example.jwt_test.DTO.Login;
import com.example.jwt_test.DTO.Sinup;
import com.example.jwt_test.service.permetAllService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class permetall {

final private permetAllService permetAllService;

    @PostMapping("/login")
    public ResponseEntity<GlobalResponce<?>> login(@RequestBody Login login) {
        permetAllService.login(login);
        return new ResponseEntity<>(new GlobalResponce<>(permetAllService.login(login)), HttpStatus.OK );
    }

    @GetMapping("/login/home")
    public ResponseEntity<GlobalResponce<?>> loginHome() {
        return new ResponseEntity<>(new GlobalResponce<>(" hello user lahlah"), HttpStatus.OK );
    }

    @GetMapping("/login/admin")
    public ResponseEntity<GlobalResponce<?>> loginAdmin() {
        return new ResponseEntity<>(new GlobalResponce<>(" hello user lahlah admin"), HttpStatus.OK );
    }

    @PostMapping("/login/admin/sinup")
    public ResponseEntity<GlobalResponce<?>> loginAdminSinup(@RequestBody Sinup sinup ) {
        permetAllService.sinup(sinup);
        return new ResponseEntity<>(new GlobalResponce<>(" trb7 "), HttpStatus.OK );
    }
}
