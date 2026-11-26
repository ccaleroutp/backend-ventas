/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.utp.backend.ventas.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.utp.backend.ventas.entity.Usuario;
import pe.edu.utp.backend.ventas.service.UsuarioService;

/**
 *
 * @author Christiam Calero
 */
@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<Usuario>> listar() {

        List<Usuario> usuarios = usuarioService.listar();

        return ResponseEntity.status(HttpStatus.OK).body(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscar(@PathVariable Integer id) {
        Optional<Usuario> optUsuario = usuarioService.buscar(id);

        if (optUsuario.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(optUsuario.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping
    public ResponseEntity<Usuario> guardar(@RequestBody Usuario usuario) {
        Usuario nuevoUsuario = usuarioService.guardar(usuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@RequestBody Usuario usuario, @PathVariable Integer id) {

        Optional<Usuario> optUsuario = usuarioService.buscar(id);
        if (optUsuario.isPresent()) {

            Usuario updUsuaro = new Usuario();

            updUsuaro.setId(id);

            updUsuaro.setUsuario(usuario.getUsuario());
            updUsuaro.setClave(usuario.getClave());
            updUsuaro.setFechActualiza(LocalDateTime.now());

            return ResponseEntity.status(HttpStatus.OK).body(usuarioService.guardar(updUsuaro));

        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        Optional<Usuario> optUsuario = usuarioService.buscar(id);
        if (optUsuario.isPresent()) {
            usuarioService.eliminar(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}
