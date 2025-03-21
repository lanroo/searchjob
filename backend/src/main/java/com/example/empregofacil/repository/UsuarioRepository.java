package com.example.empregofacil.repository;

import com.example.empregofacil.model.TipoUsuario;
import com.example.empregofacil.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    
    Boolean existsByEmail(String email);
    
    List<Usuario> findByTipoUsuario(TipoUsuario tipoUsuario);
    
    List<Usuario> findByNomeContainingIgnoreCase(String nome);
    
    List<Usuario> findByAtivoTrue();
} 