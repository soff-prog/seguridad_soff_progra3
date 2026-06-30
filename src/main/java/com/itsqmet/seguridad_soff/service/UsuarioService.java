package com.itsqmet.seguridad_soff.service;

import com.itsqmet.seguridad_soff.model.Usuario;
import com.itsqmet.seguridad_soff.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public List<Usuario> obtenerTodos() {return  usuarioRepository.findAll(); }

    public Optional<Usuario> obtenerPorId(Long id) {return  usuarioRepository.findById(id); }

    public Optional<String> registrar(Usuario usuario) {
        if (usuarioRepository.existsByUsername(usuario.getUsername())) {
            return Optional.of("El username ya esta en uso");
        }
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            return Optional.of("El email ya esta en uso");
        }

        String passwordHasheado = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(passwordHasheado);

        usuarioRepository.save(usuario);
        return Optional.empty();
    }

}
