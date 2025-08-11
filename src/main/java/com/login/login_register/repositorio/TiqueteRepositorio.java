package com.login.login_register.repositorio;



import com.login.login_register.modelo.Tiquete;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TiqueteRepositorio extends JpaRepository<Tiquete, Long> {

    // Consulta para obtener la atracción más ingresada (con nombre de la atracción)
    @Query("SELECT a.nombre, COUNT(t) FROM Tiquete t JOIN t.atraccion a GROUP BY a.nombre ORDER BY COUNT(t) DESC")
    List<Object[]> findMostVisitedAttraction();

    // Consulta para obtener la atracción menos ingresada (con nombre de la atracción)
    @Query("SELECT a.nombre, COUNT(t) FROM Tiquete t JOIN t.atraccion a GROUP BY a.nombre ORDER BY COUNT(t) ASC")
    List<Object[]> findLeastVisitedAttraction();
}
