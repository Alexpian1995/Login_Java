package com.login.login_register.controlador;


import com.login.login_register.modelo.Tiquete;
import com.login.login_register.servicio.TiqueteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tiquetes")
public class TiqueteController {

    @Autowired
    private TiqueteService tiqueteService;

    // Obtener todos los tiquetes
    @GetMapping
    public List<Tiquete> obtenerTiquetes() {
        return tiqueteService.obtenerTodosLosTiquetes();
    }

    // Obtener un tiquete por su ID
    @GetMapping("/{id}")
    public ResponseEntity<Tiquete> obtenerTiquetePorId(@PathVariable("id") Long id) {
        Optional<Tiquete> tiquete = tiqueteService.obtenerTiquetePorId(id);
        return tiquete.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Registrar un nuevo tiquete
    @PostMapping
    public ResponseEntity<Tiquete> registrarTiquete(@RequestBody Tiquete tiquete) {
        Tiquete nuevoTiquete = tiqueteService.registrarTiquete(tiquete);
        return new ResponseEntity<>(nuevoTiquete, HttpStatus.CREATED);
    }

    // Actualizar un tiquete
    @PutMapping("/{id}")
    public ResponseEntity<Tiquete> actualizarTiquete(@PathVariable("id") Long id, @RequestBody Tiquete tiquete) {
        Tiquete tiqueteActualizado = tiqueteService.actualizarTiquete(id, tiquete);
        if (tiqueteActualizado != null) {
            return ResponseEntity.ok(tiqueteActualizado);
        }
        return ResponseEntity.notFound().build();
    }

    // Eliminar un tiquete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTiquete(@PathVariable("id") Long id) {
        if (tiqueteService.eliminarTiquete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> eliminarTodosLosTiquetes() {
        tiqueteService.eliminarTodosLosTiquetes();
        return ResponseEntity.noContent().build();
    }
}