package com.login.login_register.controlador;

import com.login.login_register.modelo.Cliente;
import com.login.login_register.servicio.ClienteServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "http://localhost:63342")
public class ClienteController {

    @Autowired
    private ClienteServicio clienteServicio;

    @PostMapping
    public ResponseEntity<Cliente> registrarCliente(@RequestBody Cliente cliente) {
        try {
            cliente.actualizarPublicidad();
            Cliente nuevoCliente = clienteServicio.registrarCliente(cliente);
            return ResponseEntity.ok(nuevoCliente);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public List<Cliente> obtenerClientes() {
        return clienteServicio.obtenerClientes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarClientePorId(@PathVariable Long id) {
        Optional<Cliente> cliente = clienteServicio.buscarClientePorId(id);
        return cliente.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/frecuencia/{documento}")
    public ResponseEntity<Integer> obtenerFrecuenciaPorDocumento(@PathVariable String documento) {
        int frecuencia = clienteServicio.contarPorDocumento(documento);
        return ResponseEntity.ok(frecuencia);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(@PathVariable Long id, @RequestBody Cliente clienteActualizado) {
        Optional<Cliente> clienteExistenteOpt = clienteServicio.buscarClientePorId(id);

        if (!clienteExistenteOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Cliente clienteExistente = clienteExistenteOpt.get();

        // Actualizar solo los campos modificables
        clienteExistente.setNombre(clienteActualizado.getNombre());
        clienteExistente.setCorreo(clienteActualizado.getCorreo());
        clienteExistente.setDocumento(clienteActualizado.getDocumento());
        clienteExistente.setEdad(clienteActualizado.getEdad());
        clienteExistente.setEstatura(clienteActualizado.getEstatura());
        clienteExistente.setFrecuenciaVisitas(clienteActualizado.getFrecuenciaVisitas());
        clienteExistente.setPublicidad(clienteActualizado.isPublicidad());
        clienteExistente.setTelefono(clienteActualizado.getTelefono());
        clienteExistente.setTelefonoContacto(clienteActualizado.getTelefonoContacto());
        clienteExistente.setContactoEmergencia(clienteActualizado.getContactoEmergencia());

        clienteExistente.actualizarPublicidad();

        Cliente clienteGuardado = clienteServicio.actualizarCliente(clienteExistente);

        return ResponseEntity.ok(clienteGuardado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id) {
        boolean eliminado = clienteServicio.eliminarCliente(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping
    public ResponseEntity<Void> eliminarTodosLosClientes() {
        clienteServicio.eliminarTodosLosClientes();
        return ResponseEntity.noContent().build();
    }
}
