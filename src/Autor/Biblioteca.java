/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Autor;

import java.util.ArrayList;


public class Biblioteca {
    private String nombre;
    private String ubicacion;
    private ArrayList<Libro> libros;

    public Biblioteca() {
        libros = new ArrayList<>();
    }
    public Biblioteca(String nombre, String ubicacion){
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        libros = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public boolean add(Libro e) {
        return libros.add(e);
    }
    
    public boolean add(String titulo, String autor, int publicacion) {
        return libros.add(new Libro(titulo, autor, publicacion));
    }

    @Override
    public String toString() {
        return "Biblioteca{" + "nombre=" + nombre + ", ubicacion=" + ubicacion + ", libros=" + libros + '}';
    }
    
}
