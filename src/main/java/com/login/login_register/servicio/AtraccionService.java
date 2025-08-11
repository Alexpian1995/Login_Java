package com.login.login_register.servicio;



import com.login.login_register.modelo.Atraccion;
import com.login.login_register.repositorio.AtraccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AtraccionService {

    private final AtraccionRepository atraccionRepository;

    @Autowired
    public AtraccionService(AtraccionRepository atraccionRepository) {
        this.atraccionRepository = atraccionRepository;
    }

    // Obtener todas las atracciones
    public List<Atraccion> obtenerTodasLasAtracciones() {
        return atraccionRepository.findAll();
    }

    // Obtener una atracción por ID
    public Optional<Atraccion> obtenerAtraccionPorId(Long id) {
        return atraccionRepository.findById(id);
    }

    // Crear una nueva atracción
    public Atraccion crearAtraccion(Atraccion atraccion) {
        return atraccionRepository.save(atraccion);
    }

    // Actualizar una atracción existente
    public Atraccion actualizarAtraccion(Long id, Atraccion atraccion) {
        if (atraccionRepository.existsById(id)) {
            atraccion.setId(id);
            return atraccionRepository.save(atraccion);
        }
        return null;  // Retornar null si la atracción no existe
    }

    // Eliminar una atracción por ID
    public boolean eliminarAtraccion(Long id) {
        if (atraccionRepository.existsById(id)) {
            atraccionRepository.deleteById(id);
            return true;
        }
        return false;  // Retornar false si no existe
    }
}
