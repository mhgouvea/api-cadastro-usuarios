package com.projeto.cadastro_usuario.repository;

import com.projeto.cadastro_usuario.model.Endereco;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface EnderecoRepository extends MongoRepository<Endereco,String> {

}
