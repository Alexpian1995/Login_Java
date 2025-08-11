package com.login.login_register.repositorio;


import com.login.login_register.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {

    // Consulta personalizada para encontrar clientes con documentos duplicados
    @Query("SELECT c.nombre AS nombre, c.documento AS documento, COUNT(c) AS cantidadRegistros, " +
            "SUM(c.frecuenciaVisitas) AS frecuenciaVisitas " +
            "FROM Cliente c WHERE c.documento IN (" +
            "SELECT c2.documento FROM Cliente c2 GROUP BY c2.documento HAVING COUNT(c2.documento) > 1) " +
            "GROUP BY c.nombre, c.documento")
    List<Map<String, Object>> findClientesConDocumentosDuplicados();
    int countByDocumento(String documento);

}
