package com.login.login_register.controlador;



import com.login.login_register.modelo.Atraccion;
import com.login.login_register.repositorio.AtraccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:63342")  // Permite las peticiones desde el frontend en http://localhost:63342
@RequestMapping("/api/atracciones")  // Base URL para todas las peticiones
public class AtraccionController {

    @Autowired
    private AtraccionRepository atraccionRepository;  // Inyecta la instancia del repositorio

    // Obtener todas las atracciones
    @GetMapping
    public ResponseEntity<?> obtenerAtracciones() {
        try {
            List<Atraccion> atracciones = atraccionRepository.findAll();

            // Asegurarse de que los valores nulos sean reemplazados por valores predeterminados
            for (Atraccion atraccion : atracciones) {
                if (atraccion.getAlturaMinima() == null) {
                    atraccion.setAlturaMinima(0.0f);  // Valor predeterminado
                }
                if (atraccion.getCapacidadActual() == null) {
                    atraccion.setCapacidadActual(0);  // Valor predeterminado
                }
                if (atraccion.getUltimoMantenimiento() == null) {
                    atraccion.setUltimoMantenimiento(LocalDateTime.now());  // Valor predeterminado
                }
            }

            return ResponseEntity.ok(atracciones);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al obtener las atracciones: " + e.getMessage());
        }
    }

    // Obtener una atracción por ID
    @GetMapping("/{id}")
    public ResponseEntity<Atraccion> obtenerAtraccionPorId(@PathVariable Long id) {
        Optional<Atraccion> atraccion = atraccionRepository.findById(id);

        if (atraccion.isPresent()) {
            Atraccion atraccionEncontrada = atraccion.get();

            // Comprobar y reemplazar valores nulos por valores predeterminados
            if (atraccionEncontrada.getAlturaMinima() == null) {
                atraccionEncontrada.setAlturaMinima(0.0f);  // Valor predeterminado
            }
            if (atraccionEncontrada.getCapacidadActual() == null) {
                atraccionEncontrada.setCapacidadActual(0);  // Valor predeterminado
            }
            if (atraccionEncontrada.getUltimoMantenimiento() == null) {
                atraccionEncontrada.setUltimoMantenimiento(LocalDateTime.now());  // Valor predeterminado
            }

            return ResponseEntity.ok(atraccionEncontrada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Crear una nueva atracción
    @PostMapping
    public ResponseEntity<?> crearAtraccion(@RequestBody Atraccion atraccion) {
        // Validación de capacidad máxima
        if (atraccion.getCapacidadMaxima() <= 0) {
            return ResponseEntity.badRequest().body("La capacidad máxima debe ser mayor a 0.");
        }

        // Validación de campos obligatorios
        if (atraccion.getNombre() == null || atraccion.getNombre().isEmpty()) {
            return ResponseEntity.badRequest().body("El nombre de la atracción es obligatorio.");
        }

        // Guardar la atracción
        try {
            Atraccion nuevaAtraccion = atraccionRepository.save(atraccion);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaAtraccion);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al crear la atracción: " + e.getMessage());
        }
    }

    // Actualizar una atracción existente
    @PutMapping("/{id}")
    public ResponseEntity<Atraccion> actualizarAtraccion(@PathVariable Long id, @RequestBody Atraccion atraccion) {
        if (!atraccionRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        // Actualizar el ID de la atracción y guardar los cambios
        atraccion.setId(id);
        Atraccion atraccionActualizada = atraccionRepository.save(atraccion);
        return ResponseEntity.ok(atraccionActualizada);
    }

    // Eliminar una atracción por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarAtraccion(@PathVariable Long id) {
        if (!atraccionRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        atraccionRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
