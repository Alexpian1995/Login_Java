package com.login.login_register.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistaClienteController {

    @GetMapping("/clientes")
    public String mostrarClientes() {
        return "clientes"; // Spring buscará templates/clientes.html
    }
}
