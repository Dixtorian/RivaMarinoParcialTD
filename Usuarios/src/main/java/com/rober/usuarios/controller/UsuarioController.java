package com.rober.usuarios.controller;

import com.rober.usuarios.dto.UsuarioDTO;
import com.rober.usuarios.model.Usuario;
import com.rober.usuarios.repository.UsuarioRepository;
import com.rober.usuarios.routes.ApiRoutes;
import lombok.RequiredArgsConstructor;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(ApiRoutes.USUARIOS)
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    @Operation(summary = "Login de usuario", description = "Valida el idUsuario y la clave para permitir el acceso")
    @PostMapping(ApiRoutes.LOGIN)
    public ResponseEntity<String> login(@RequestBody Usuario usuario) {
        Usuario user = usuarioRepository.findById(usuario.getIdUsuario()).orElse(null);
        log.info("Buscando usuario con id: {}", usuario.getIdUsuario());
        if (user != null) {
            log.info("Clave de base de datos: {}", user.getClave());
            log.info("Clave enviada: {}", usuario.getClave());
        }
        if (user != null && user.getClave().equals(usuario.getClave())) {
            return ResponseEntity.ok("Login exitoso");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuario o clave incorrectos");
        }
    }
    @PostMapping(ApiRoutes.CREAR)
    public String crear(@RequestBody UsuarioDTO entity) {
        Usuario nuevoUsuario = new Usuario(entity.getNoidUsuarioDTO() ,entity.getNonombreDTO(), entity.getNoclaveDTO());
        Usuario nuevoUsuarioGuardar =  usuarioRepository.save(nuevoUsuario);
        return "Usuario creado";
    }
}
