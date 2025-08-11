package com.login.login_register.servicio;

import com.login.login_register.modelo.Cliente;
import com.login.login_register.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServicio {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    // Registrar un nuevo cliente
    public Cliente registrarCliente(Cliente cliente) {
        cliente.actualizarPublicidad();  // Actualizar publicidad antes de guardar
        return clienteRepositorio.save(cliente);
    }

    // Obtener todos los clientes
    public List<Cliente> obtenerClientes() {
        return clienteRepositorio.findAll();
    }

    // Buscar un cliente por su ID
    public Optional<Cliente> buscarClientePorId(Long id) {
        return clienteRepositorio.findById(id);
    }

    // Actualizar un cliente existente
    public Cliente actualizarCliente(Cliente cliente) {
        if (clienteRepositorio.existsById(cliente.getId())) {
            // Importante: no modificar fechaRegistro en actualización
            Cliente existente = clienteRepositorio.findById(cliente.getId()).get();

            // Asegurar que fechaRegistro no sea nula
            if (cliente.getFechaRegistro() == null) {
                cliente.setFechaRegistro(existente.getFechaRegistro());
            }

            cliente.actualizarPublicidad();  // Actualizar publicidad
            return clienteRepositorio.save(cliente);
        }
        return null;
    }

    // Eliminar un cliente
    public boolean eliminarCliente(Long id) {
        if (clienteRepositorio.existsById(id)) {
            clienteRepositorio.deleteById(id);
            return true;
        }
        return false;
    }

    // Contar cuántas veces se ha registrado un cliente con un documento específico
    public int contarPorDocumento(String documento) {
        return clienteRepositorio.countByDocumento(documento);
    }


    // Eliminar todos los clientes
    @Transactional
    public void eliminarTodosLosClientes() {
        clienteRepositorio.deleteAll();
    }
}
