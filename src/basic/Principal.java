/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package basic;

import java.util.HashSet;
import java.util.Set;



public class Principal {
    public static void main(String[] args) {
        Persona p = new Persona(); //Construye o instancia un objeto
        p.setNombre("Sergio"); 
        //El objeto p, tiene como atributo nombre "Sergio"
        
        //Devolvemos en un String el valor del atributo y lo mostramos con un sout
        //Una vez generado con el IDE trabajamos con los setters y getters
        p.setAltura(1.90);
        p.setEdad(19);
        System.out.println(p.getNombre() + " " + p.getEdad() + " " + p.getAltura());
    }
}
