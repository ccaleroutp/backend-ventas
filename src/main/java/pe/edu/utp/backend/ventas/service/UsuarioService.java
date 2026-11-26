/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.utp.backend.ventas.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.utp.backend.ventas.entity.Usuario;
import pe.edu.utp.backend.ventas.repository.UsuarioRepository;

/**
 *
 * @author Christiam Calero
 */
@Service
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscar(Integer id) {
        return usuarioRepository.findById(id);
    }

    public Usuario guardar(Usuario usuario) {
        
        if(usuario.getUsuario().length() < 50){
            return usuarioRepository.save(usuario);
        }
        
        return null;
    }

    public void eliminar(Integer id) {
        usuarioRepository.deleteById(id);
    }    
}
