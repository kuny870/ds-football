package net.ds.football.common.utils;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.experimental.UtilityClass;

@UtilityClass
public class AppHelper {

	public boolean isAppAutoLogin(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null && cookies.length != 0) {
            Cookie[] var3 = cookies;
            int var4 = cookies.length;

            for(int var5 = 0; var5 < var4; ++var5) {
                Cookie cookie = var3[var5];
                if ("lg-stt".equals(cookie.getName())) {
                    if ("appAutoLogin".equals(cookie.getValue())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

}