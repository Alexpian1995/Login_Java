package com.login.login_register.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistaTiqueteController {
    @GetMapping("/tiquetes")
    public String mostrarTiquetes() {
        return "tiquetes";
    }
}
