package com.login.login_register.repositorio;

import com.login.login_register.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepositorio  extends JpaRepository<Usuario, Long> {
   public Usuario findByEmail(String email);
}
