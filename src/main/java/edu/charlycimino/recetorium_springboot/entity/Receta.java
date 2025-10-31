/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.charlycimino.recetorium_springboot.entity; 
 
import jakarta.persistence.Entity; 
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 
import jakarta.persistence.Id; 
import lombok.AllArgsConstructor; 
import lombok.Getter; 
import lombok.NoArgsConstructor; 
 
@Entity 
@Getter // Al estar a nivel de clase, genera automáticamente el método getter para cada uno de los atributos 
@NoArgsConstructor // Lombok genera un constructor sin argumentos 
@AllArgsConstructor // Lombok genera un constructor con un argumento para cada atributos 
public class Receta {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id; 
    private String nombre; 
    private String foto; 
    private String instrucciones; 
 
    public void setNombre(String nombre) { 
        if (nombre == null || nombre.trim().isEmpty()) { 
            throw new IllegalArgumentException("El título de la receta no puede estar vacío."); 
        } 
        this.nombre = nombre; 
    } 
 
    public void setFoto(String foto) { 
        if (foto != null && foto.matches(".*\\.(png|jpg|jpeg|gif|svg)$")) { 
            this.foto = foto; 
        } 
    } 
 
    public void setInstrucciones(String instrucciones) { 
        if (instrucciones == null || instrucciones.trim().isEmpty()) { 
            throw new IllegalArgumentException("La descripción de la receta no puede estar vacía."); 
        } 
        this.instrucciones = instrucciones; 
    } 
 
} 