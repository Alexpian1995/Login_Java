package com.login.login_register.controlador;



import com.login.login_register.modelo.Mantenimiento;
import com.login.login_register.servicio.MantenimientoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mantenimiento")
public class MantenimientoController {

    @Autowired
    private MantenimientoService mantenimientoService;

    // Obtener todos los mantenimientos
    @GetMapping
    public List<Mantenimiento> obtenerTodos() {
        return mantenimientoService.obtenerTodos();
    }

    // Obtener mantenimiento por ID
    @GetMapping("/{id}")
    public ResponseEntity<Mantenimiento> obtenerPorId(@PathVariable Long id) {
        Optional<Mantenimiento> mantenimiento = mantenimientoService.obtenerPorId(id);
        if (mantenimiento.isPresent()) {
            return new ResponseEntity<>(mantenimiento.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Actualizar mantenimiento
    @PutMapping("/{id}")
    public ResponseEntity<Mantenimiento> actualizarMantenimiento(@PathVariable Long id, @RequestBody Mantenimiento mantenimiento) {
        Optional<Mantenimiento> mantenimientoExistente = mantenimientoService.obtenerPorId(id);
        if (mantenimientoExistente.isPresent()) {
            mantenimiento.setId(id);  // Asegurarse de que el ID es el mismo al actualizar
            Mantenimiento actualizado = mantenimientoService.guardar(mantenimiento);
            return new ResponseEntity<>(actualizado, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
