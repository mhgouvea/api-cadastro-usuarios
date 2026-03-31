package com.projeto.cadastro_usuario.controller;


import com.projeto.cadastro_usuario.model.Endereco;
import com.projeto.cadastro_usuario.repository.EnderecoRepository;
import com.projeto.cadastro_usuario.service.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


@RestController
public class EnderecoController {

    @Autowired
    private EnderecoService enderecoService;

    @PostMapping("/endereco")
    public Endereco save(Endereco endereco){
        return enderecoService.save(endereco);
    }

    @GetMapping("/endereco")
    public List<Endereco> findAll(){
        return enderecoService.findAll();
    }




}
