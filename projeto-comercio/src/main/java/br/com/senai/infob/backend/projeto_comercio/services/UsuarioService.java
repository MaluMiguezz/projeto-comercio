package br.com.senai.infob.backend.projeto_comercio.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.senai.infob.backend.projeto_comercio.models.Usuario;
import br.com.senai.infob.backend.projeto_comercio.reporitories.UsuarioRepository;

@Service 
public class UsuarioService {
    @Autowired 
    UsuarioRepository usuarioRepository;

    public Usuario salvar(Usuario usuario) {
         return usuarioRepository.save(usuario);
    }

    public Long count() {
        return usuarioRepository.count();
    }
}
