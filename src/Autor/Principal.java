/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Autor;

public class Principal {
    public static void main(String[] args) {
     /* Libro l1 = new Libro();
        System.out.println(l1);
        
        Libro l2 = new Libro("Mortadelo y Filemón", "Ibañez", 1998);
        //System.out.println(l2);
        String descripcion = l2.toString();
        System.out.println(descripcion);
        l2.mostrarAutor();
        
        Librodeficcion l3 = new Librodeficcion("Los juegos del hambre", "Suzanne Collins", 2008, "Ficción");
        System.out.println(l3);
        l3.mostrarAutor();
        */
        Biblioteca b1 = new Biblioteca("Biblioteca Pública Municipal Gloria Fuertes", "Av. de Logroño, 179");
        b1.add("Mortadelo y Filemón", "Ibañez", 1998);
        Librodeficcion l1 = new Librodeficcion("Los juegos del hambre", "Suzanne Collins", 2008, "Ficción");
        b1.add(l1);
        
        System.out.println(b1);
    }
}
