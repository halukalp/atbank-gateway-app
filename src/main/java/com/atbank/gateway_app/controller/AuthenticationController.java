package com.atbank.gateway_app.controller;

import com.atbank.gateway_app.model.entity.User;
import com.atbank.gateway_app.model.service.AbstractAuthenticationService;
import com.atbank.gateway_app.model.service.AbstractUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("api/authentication")
@RestController
public class AuthenticationController
{

    @Autowired
    private AbstractAuthenticationService authenticationService;

    @Autowired
    private AbstractUserService userService;

    // 21.12.2026 signIn() tanimindan baslamaktadir.
    // *************1
    // -> AbstractAuthenticationService ve AuthenticationService tanimlanacak.
    @PostMapping("sign-in")
    public ResponseEntity<String> signIn(@RequestBody User user)
    {
        String signInJWT = authenticationService.generateJWT(user);

        return new ResponseEntity<>(signInJWT, HttpStatus.OK);
    }

    @PostMapping("sign-up")
    public ResponseEntity<User> signUp(@RequestBody User user)
    {
        if(userService.findByUsername(user.getUsername()).isPresent())
        {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }

        return new ResponseEntity<>(userService.insert(user), HttpStatus.CREATED);
    }

}
