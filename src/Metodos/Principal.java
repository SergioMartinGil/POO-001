/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Metodos;

/**
 
 */

public class Principal {
    public static void main(String[] args) {
        Pelicula p1 = new Pelicula("La milla verde",189);
        Pelicula p2 = new Pelicula("El resplandor",167);
        Pelicula p3 = new Pelicula("Depredador 2",98);
        Pelicula p4 = new Pelicula("Airbag",189);
        System.out.println("El número de películas es: "+ Pelicula.getContador());
    
    }
}
