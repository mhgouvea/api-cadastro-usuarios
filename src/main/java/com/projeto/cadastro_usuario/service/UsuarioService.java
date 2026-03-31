package com.projeto.cadastro_usuario.service;

import com.projeto.cadastro_usuario.model.Usuario;
import com.projeto.cadastro_usuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario save(Usuario usuario){
        return  usuarioRepository.save(usuario);
    }
    public List<Usuario> findAll(){
        return  usuarioRepository.findAll();
    }

}
