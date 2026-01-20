package com.toyza.security.oauth;

import com.toyza.entity.User;
import com.toyza.enums.Provider;
import com.toyza.enums.Role;
import com.toyza.repository.UserRepository;
import com.toyza.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final OAuth2Properties oAuth2Properties;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication
    ) throws IOException {

        OAuth2AuthenticationToken oauthToken =
                (OAuth2AuthenticationToken) authentication;

        OAuth2User oauthUser = oauthToken.getPrincipal();
        String registrationId = oauthToken.getAuthorizedClientRegistrationId();

        String email = oauthUser.getAttribute("email");
        if (email == null) {
            throw new IllegalStateException("Email not provided");
        }

        OAuthUserInfo userInfo =
                "google".equals(registrationId)
                        ? new OAuthUserInfo(
                        oauthUser.getAttribute("given_name"),
                        oauthUser.getAttribute("family_name"),
                        Provider.GOOGLE)
                        : new OAuthUserInfo(
                        oauthUser.getAttribute("first_name"),
                        oauthUser.getAttribute("last_name"),
                        Provider.FACEBOOK);

        User user = userRepository.findByEmail(email)
                .orElseGet(() -> userRepository.save(
                        User.builder()
                                .email(email)
                                .firstName(userInfo.firstName())
                                .lastName(userInfo.lastName())
                                .role(Role.CUSTOMER)
                                .provider(userInfo.provider())
                                .enabled(true)
                                .accountNonLocked(true)
                                .profileCompleted(false)
                                .build()
                ));

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        response.getWriter().write("""
    {
      "accessToken": "%s",
      "refreshToken": "%s",
      "profileCompleted": %s
    }
    """.formatted(
                accessToken,
                refreshToken,
                user.isProfileCompleted()
        ));

        SecurityContextHolder.clearContext();
    }

}
