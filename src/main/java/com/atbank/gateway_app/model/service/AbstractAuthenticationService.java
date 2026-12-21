package com.atbank.gateway_app.model.service;

import com.atbank.gateway_app.model.entity.User;
import com.atbank.gateway_app.security.jwt.JWTProvidable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;


// *************2
// islemlerin yapilacagi sinif degiskenleri ve generateJWT() metodu tanimlandi.
// Buradan -> AuthentiicationService'e gidilir ve generateJWT() metodu anlatildi.
public abstract class AbstractAuthenticationService
{
    /*
        Kimlikl dogrulama servisinde yani AuthenticationService'de
        asagidaki @Autowired degiskenler kullanilarak islemler yapilacak.
     */
    @Autowired
    protected JWTProvidable jwtProvidable;

    @Autowired
    protected AuthenticationManager authenticationManager;

    /**
     *
     * @param user
     *  sign-in islemlerinde bilgileri girilen kullanici
     *
     * @return
     *      kimligi dogrulanmis kullanici icin olusturulan JWT (token).
     *      Eger kimlik dogrulama hatasi meydana gelirse, null
     */
    public abstract String generateJWT(User user);

}
