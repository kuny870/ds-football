package net.ds.football.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class MainController {

    /**
     * 메인페이지
     */
    @GetMapping("/main")
    public String main() {
        return "/pages/main";
    }

}