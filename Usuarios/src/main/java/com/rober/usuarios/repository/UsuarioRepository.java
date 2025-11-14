package com.rober.usuarios.repository;

import com.rober.usuarios.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    Usuario findByIdUsuario(String idUsuario);
}
