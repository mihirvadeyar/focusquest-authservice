package com.focusquest.authservice.translator;

import com.focusquest.authservice.model.User;
import org.springframework.security.oauth2.core.user.OAuth2User;

public class UserTranslator {

    public static User createUserFromAuth(OAuth2User authUser){
        User user = new User();
        user.setEmail(authUser.getAttribute("email"));
        user.setName(authUser.getAttribute("name"));
        return user;
    }
}
