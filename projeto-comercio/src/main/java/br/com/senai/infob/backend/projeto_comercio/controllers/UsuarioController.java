package br.com.senai.infob.backend.projeto_comercio.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.infob.backend.projeto_comercio.models.Usuario;
import br.com.senai.infob.backend.projeto_comercio.services.UsuarioService;

@RestController 
@RequestMapping("/usuario")
public class UsuarioController {
    @Autowired 
    UsuarioService usuarioService;

    @PostMapping("/salvar")
    public Usuario salvar(@RequestBody Usuario usuario) {
        return usuarioService.salvar(usuario);
    }

    @GetMapping("/count")
    public Long count() {
        return usuarioService.count();
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String senha) {
        boolean logou = usuarioService.login(email, senha);
        if (logou) {
            return "Login efetuado.";
        }
        return "Credenciais inválidas.";
    }
}