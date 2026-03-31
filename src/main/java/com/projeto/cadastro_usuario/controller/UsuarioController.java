package com.projeto.cadastro_usuario.controller;
import com.projeto.cadastro_usuario.model.Endereco;
import com.projeto.cadastro_usuario.model.Usuario;
import com.projeto.cadastro_usuario.repository.EnderecoRepository;
import com.projeto.cadastro_usuario.service.EnderecoService;
import com.projeto.cadastro_usuario.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/usuario")
    public Usuario save(@RequestBody Usuario usuario){
        return usuarioService.save(usuario);
    }

    @GetMapping("/usuario")
    public List<Usuario> findAll(){
        return usuarioService.findAll();
    }


}
