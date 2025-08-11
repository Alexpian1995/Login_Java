package com.login.login_register.controlador;



import com.login.login_register.repositorio.ClienteRepositorio;
import com.login.login_register.repositorio.TiqueteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    @Autowired
    private ClienteRepositorio clienteRepository;

    @Autowired
    private TiqueteRepositorio tiqueteRepository;

    // Endpoint para obtener el número total de clientes registrados
    @GetMapping("/personasRegistradas")
    public Map<String, Long> obtenerCantidadDeClientes() {
        long totalClientes = clienteRepository.count();  // Contamos el total de clientes
        return Map.of("totalClientes", totalClientes);   // Retornamos el número total
    }

    // Endpoint para obtener los clientes con documentos duplicados
    @GetMapping("/clientesDuplicados")
    public List<Map<String, Object>> obtenerClientesDuplicados() {
        return clienteRepository.findClientesConDocumentosDuplicados();  // Obtenemos los clientes duplicados
    }

    // Endpoint para obtener las atracciones más ingresadas (con nombres)
    @GetMapping("/atraccionesMasIngresadas")
    public List<Object[]> obtenerAtraccionesMasIngresadas() {
        return tiqueteRepository.findMostVisitedAttraction();
    }

    // Endpoint para obtener las atracciones menos ingresadas (con nombres)
    @GetMapping("/atraccionesMenosIngresadas")
    public List<Object[]> obtenerAtraccionesMenosIngresadas() {
        return tiqueteRepository.findLeastVisitedAttraction();
    }
}
