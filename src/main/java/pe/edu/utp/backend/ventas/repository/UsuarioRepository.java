/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pe.edu.utp.backend.ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.utp.backend.ventas.entity.Usuario;

/**
 *
 * @author Christiam Calero
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{
    
}
