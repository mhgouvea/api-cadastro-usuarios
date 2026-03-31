package com.projeto.cadastro_usuario.service;


import com.projeto.cadastro_usuario.model.Endereco;
import com.projeto.cadastro_usuario.repository.EnderecoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class EnderecoService {

    @Autowired
    private EnderecoRepository enderecoRepository;

    public Endereco save(Endereco endereco){
        return enderecoRepository.save(endereco);
    }

    public List<Endereco> findAll(){
        return enderecoRepository.findAll();
    }
}
