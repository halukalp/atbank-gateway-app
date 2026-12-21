package com.atbank.gateway_app.model.service;

import com.atbank.gateway_app.model.entity.User;
import com.atbank.gateway_app.security.model.UserPrincipal;
import com.atbank.gateway_app.utility.Util;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService extends AbstractAuthenticationService
{
    // **************3
    // Buradan -> ProductController tanimina gecildi.
    @Override
    public String generateJWT(User user)
    {
        try
        {
            UsernamePasswordAuthenticationToken authenticationToken
                    =  new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword());  // *************3.4

            Authentication authentication = authenticationManager.authenticate(authenticationToken); // *************3.3

            // Bu nesneyi olusturabilmek icin, Authentication tipinde nesne gerekir.
            UserPrincipal userPrincipal =  (UserPrincipal)authentication.getPrincipal();// *************3.2

            // token uretirken, kimligi dogrulanmis kulanici kullanilir.
            // Yani, param olarak kimligi dogrulanmis kullanici yollanir.
            return jwtProvidable.generateToken(userPrincipal); // *************3.1
        }
       catch (AuthenticationException e)
       {
           Util.showGeneralExceptionInfo(e);

           return null;
       }
    }
}
