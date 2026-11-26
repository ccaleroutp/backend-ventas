/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.utp.backend.ventas.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.utp.backend.ventas.entity.Producto;
import pe.edu.utp.backend.ventas.service.ProductoService;

/**
 *
 * @author Christiam Calero
 */
@RestController
@RequestMapping("/api/v1/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public List<Producto> listar() {
        return productoService.listar();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Producto> buscar(@PathVariable Integer id) {

        Optional<Producto> productoOptional = productoService.buscar(id);

        if (productoOptional.isPresent()) {
            return ResponseEntity.ok(productoOptional.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public Producto guardar(@RequestBody Producto producto) {
        return productoService.guardar(producto);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<Producto> actualizar(@RequestBody Producto producto, 
            @PathVariable Integer id) {
        
        Optional<Producto> productoOptional = productoService.buscar(id);
        
        if (productoOptional.isPresent()) {
            Producto productoBD = productoOptional.get();
            
            productoBD.setCodigo(id);
            
            productoBD.setNombre(producto.getNombre());
            productoBD.setPrecio(producto.getPrecio());
            productoBD.setStock(producto.getStock());
            
            return ResponseEntity.ok(productoService.guardar(productoBD));
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id){
        productoService.eliminar(id);
    }
    
}
