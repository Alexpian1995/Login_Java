package com.login.login_register.servicio;



import com.login.login_register.modelo.Tiquete;
import com.login.login_register.repositorio.TiqueteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TiqueteService {

    @Autowired
    private TiqueteRepositorio tiqueteRepositorio;

    // Obtener todos los tiquetes
    public List<Tiquete> obtenerTodosLosTiquetes() {
        return tiqueteRepositorio.findAll();
    }

    // Obtener un tiquete por su ID
    public Optional<Tiquete> obtenerTiquetePorId(Long id) {
        return tiqueteRepositorio.findById(id);
    }

    // Registrar un nuevo tiquete
    public Tiquete registrarTiquete(Tiquete tiquete) {
        return tiqueteRepositorio.save(tiquete);
    }

    // Actualizar un tiquete existente
    public Tiquete actualizarTiquete(Long id, Tiquete tiqueteActualizado) {
        if (tiqueteRepositorio.existsById(id)) {
            tiqueteActualizado.setId(id);
            return tiqueteRepositorio.save(tiqueteActualizado);
        }
        return null;
    }

    // Eliminar un tiquete por su ID
    public boolean eliminarTiquete(Long id) {
        if (tiqueteRepositorio.existsById(id)) {
            tiqueteRepositorio.deleteById(id);
            return true;
        }
        return false;
    }
    public void eliminarTodosLosTiquetes() {
        tiqueteRepositorio.deleteAll();
    }

}
