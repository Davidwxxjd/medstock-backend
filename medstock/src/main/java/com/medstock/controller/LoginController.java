package com.medstock.controller;

import com.medstock.model.Usuario;
import com.medstock.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/login")
@CrossOrigin("*")
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @PostMapping
    public ResponseEntity<?> login(@RequestBody Usuario usuario) {

        Optional<Usuario> user = usuarioRepository
                .findByLoginAndSenha(usuario.getLogin(), usuario.getSenha());

        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.status(401).body("Credenciais inválidas");
        }
    }
}