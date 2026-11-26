/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.edu.utp.backend.ventas.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;

/**
 *
 * @author Christiam Calero
 */
@Entity
@Table(name = "tbl_usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuarioId")
    private Integer id;

    @Column(nullable = false, length = 50)
    private String usuario;

    @Column(nullable = false, length = 50)
    private String clave;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime fechCreacion;

    private LocalDateTime fechActualiza;

    public Usuario() {
    }

    
    public Usuario(Integer id, String usuario, String clave, LocalDateTime fechCreacion, LocalDateTime fechActualiza) {
        this.id = id;
        this.usuario = usuario;
        this.clave = clave;
        this.fechCreacion = fechCreacion;
        this.fechActualiza = fechActualiza;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public LocalDateTime getFechCreacion() {
        return fechCreacion;
    }

    public void setFechCreacion(LocalDateTime fechCreacion) {
        this.fechCreacion = fechCreacion;
    }

    public LocalDateTime getFechActualiza() {
        return fechActualiza;
    }

    public void setFechActualiza(LocalDateTime fechActualiza) {
        this.fechActualiza = fechActualiza;
    }
    
    
    
}
