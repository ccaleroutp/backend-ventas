/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.utp.backend.ventas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.utp.backend.ventas.entity.Producto;

/**
 *
 * @author Christiam Calero
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer>{
    
}
