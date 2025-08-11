package com.login.login_register.repositorio;



import com.login.login_register.modelo.Tiquete;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TipoTiqueteRepository extends JpaRepository<Tiquete, Long> {
}
