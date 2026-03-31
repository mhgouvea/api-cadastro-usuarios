package com.projeto.cadastro_usuario.repository;

import com.projeto.cadastro_usuario.model.Usuario;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.repository.MongoRepository;


import java.util.List;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario,String> {
    List<Usuario> findByNome(String nome);
}

