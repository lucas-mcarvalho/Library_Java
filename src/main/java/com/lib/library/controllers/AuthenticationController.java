package com.lib.library.controllers;

import com.lib.library.infra.security.TokenService;
import com.lib.library.models.AuthenticationDTO;
import com.lib.library.models.LoginResponseDTO;
import com.lib.library.models.RegisterDTO;
import com.lib.library.models.User;
import com.lib.library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Repository;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/auth")
public class AuthenticationController {





    @Autowired
    private TokenService tokenService;


    @Autowired
   private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository repository;

    @PostMapping(value = "/login")
    public ResponseEntity login(@RequestBody @Validated AuthenticationDTO authencationDTO)  {
        var usernamePassword = new UsernamePasswordAuthenticationToken(authencationDTO.login(),authencationDTO.password());
        var auth = authenticationManager.authenticate(usernamePassword);
        var token = tokenService.generateToken((User)auth.getPrincipal());
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @PostMapping(value =  "/register")
    public ResponseEntity register(@RequestBody @Validated RegisterDTO registerDTO){

        if(this.repository.findByLogin(registerDTO.login())!=null){
            return  ResponseEntity.badRequest().build();
        }
        String encryptedpassword = new BCryptPasswordEncoder().encode(registerDTO.password());
        User user = new User (registerDTO.login(),encryptedpassword,registerDTO.role());
        this.repository.save(user);
        return ResponseEntity.ok().build();
    }
}
