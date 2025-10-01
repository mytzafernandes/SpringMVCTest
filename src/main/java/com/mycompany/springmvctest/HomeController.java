package com.mycompany.springmvctest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String home() {
        return "index";  // Vai renderizar /WEB-INF/views/index.jsp
    }
}
