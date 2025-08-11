package com.login.login_register.servicio;



import com.login.login_register.modelo.Tiquete;
import com.login.login_register.repositorio.TipoTiqueteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TipoTiqueteService {

    @Autowired
    private TipoTiqueteRepository tipoTiqueteRepository;

    // Obtener todos los tipos de tiquetes
    public List<Tiquete> obtenerTodosLosTipos() {
        return tipoTiqueteRepository.findAll();
    }
}
