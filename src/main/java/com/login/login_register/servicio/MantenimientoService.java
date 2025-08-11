package com.login.login_register.servicio;



import com.login.login_register.modelo.Mantenimiento;
import com.login.login_register.repositorio.MantenimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MantenimientoService {

    @Autowired
    private MantenimientoRepository mantenimientoRepository;

    // Obtener todos los mantenimientos
    public List<Mantenimiento> obtenerTodos() {
        return mantenimientoRepository.findAll();
    }

    // Obtener mantenimiento por ID
    public Optional<Mantenimiento> obtenerPorId(Long id) {
        return mantenimientoRepository.findById(id);
    }

    // Crear o actualizar mantenimiento
    public Mantenimiento guardar(Mantenimiento mantenimiento) {
        return mantenimientoRepository.save(mantenimiento);
    }

    // Eliminar mantenimiento
    public void eliminar(Long id) {
        mantenimientoRepository.deleteById(id);
    }

    // Obtener mantenimientos por estado
    public List<Mantenimiento> obtenerPorEstado(String estado) {
        return mantenimientoRepository.findByEstado(estado);
    }
}
