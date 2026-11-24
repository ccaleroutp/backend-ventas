/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.utp.backend.ventas.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.utp.backend.ventas.entity.Producto;
import pe.edu.utp.backend.ventas.repository.ProductoRepository;

/**
 *
 * @author Christiam Calero
 */
@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    public Optional<Producto> buscar(Integer id) {
        return productoRepository.findById(id);
    }

    public Producto guardar(Producto producto) {
        
        if(producto.getPrecio().doubleValue() > 0.0){
            return productoRepository.save(producto);
        }
        
        return null;
    }

    public void eliminar(Integer id) {
        productoRepository.deleteById(id);
    }        
}
