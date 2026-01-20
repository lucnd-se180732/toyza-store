package com.toyza.security.oauth;

import com.toyza.enums.Provider;


public record OAuthUserInfo(
        String firstName,
        String lastName,
        Provider provider
) {
}

