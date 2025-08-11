package com.login.login_register.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistaAtraccionController {

    @GetMapping("/atracciones")
    public String mostrarAtracciones() {
        return "atracciones"; // Spring buscará templates/clientes.html
    }
}
