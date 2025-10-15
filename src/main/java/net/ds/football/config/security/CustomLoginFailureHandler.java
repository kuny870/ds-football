package net.ds.football.config.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.web.servlet.FlashMap;
import org.springframework.web.servlet.FlashMapManager;
import org.springframework.web.servlet.support.SessionFlashMapManager;

import java.io.IOException;

public class CustomLoginFailureHandler implements AuthenticationFailureHandler {

    private final String loginFormUrl;

    public CustomLoginFailureHandler(String loginFormUrl) {
        this.loginFormUrl = loginFormUrl;
    }

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        final FlashMapManager flashMapManager = new SessionFlashMapManager();
        final FlashMap flashMap = new FlashMap();

        flashMap.put("userId", request.getParameter("userId"));
        if ("Username is disabled".equals(exception.getMessage())) {
            flashMap.put("ERRORMSG", "사용 불가한 계정입니다. 관리자에게 문의해주세요.");
        } else {
            flashMap.put("ERRORMSG", "아이디나 비밀번호가 맞지 않습니다.<br>다시 확인해주세요.");
        }

        flashMapManager.saveOutputFlashMap(flashMap, request, response);

        response.sendRedirect(loginFormUrl);
    }

}
