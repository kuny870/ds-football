package net.ds.football.config.security;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.ds.football.common.utils.AppHelper;
import net.ds.football.common.utils.NullHelper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.rememberme.CookieTheftException;
import org.springframework.security.web.authentication.rememberme.TokenBasedRememberMeServices;

import java.util.Collection;

public class CustomRememberMeServices extends TokenBasedRememberMeServices {

    public CustomRememberMeServices(String key, UserDetailsService userDetailsService) {
        super(key, userDetailsService);
    }

    @Override
    public Authentication autoLogin(HttpServletRequest request, HttpServletResponse response) {
        Authentication authentication = super.autoLogin(request, response);
        if (authentication != null) {
            try {
                if (AppHelper.isAppAutoLogin(request)) {
                    String cookieValue = super.extractRememberMeCookie(request);
                    String[] cookieTokens = super.decodeCookie(cookieValue);
                    long tokenExpiryTime = Long.valueOf(cookieTokens[1]);

                    int tokenLifetime = (int) ((tokenExpiryTime - System.currentTimeMillis()) / 1000L);
                    if (tokenLifetime > 0) {
                        Cookie cookie = new Cookie(super.getCookieName(), cookieValue);
                        cookie.setMaxAge(tokenLifetime);
                        cookie.setPath("/");
                        cookie.setHttpOnly(true);
                        response.addCookie(cookie);
                    }
                }
            } catch (CookieTheftException var6) {
                this.logger.debug("Invalid remember-me cookie.");
            }
        }
        return authentication;
    }

    @Override
    public void onLoginSuccess(HttpServletRequest request, HttpServletResponse response, Authentication successfulAuthentication) {
        super.onLoginSuccess(request, response, successfulAuthentication);

        Collection<String> setCookies = response.getHeaders("Set-Cookie");
        for (String setCookie : setCookies) {
            String setCookieName = setCookie.split("=")[0];
            if (setCookieName.equals(super.getCookieName())) {
                String value = this.getCookieValue(setCookie);
                if (!NullHelper.isEmpty(value)) {
                    response.addCookie(this.createTempCookie("lg-stt", "login"));
                    response.addCookie(this.createTempCookie("rm-v", value));
                }
            }
        }
    }

    private Cookie createTempCookie(String name, String value) {
        Cookie cookie = new Cookie(name, value);
        cookie.setMaxAge(1);
        cookie.setPath("/");
        return cookie;
    }

    private String getCookieValue(String setCookie) {
        String[] parts = setCookie.split(";");
        if (parts != null && parts.length > 0) {
            String[] nameValue = parts[0].split("=");
            if (nameValue != null && nameValue.length > 1) {
                return nameValue[1];
            }
        }
        return null;
    }

}
