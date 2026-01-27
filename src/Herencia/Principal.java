/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Herencia;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Principal {
    public static void main(String[] args) {
        //Construimos una persona
        Persona p1 = new Persona("Gundi");
        //Visualizamos su nombre
        System.out.println(p1.getNombre());
        
        //Construimos un deportista
        Deportista d1 = new Deportista();
        d1.setNombre("Torrente");
        //Aparece el método de Persona
        d1.setDeporte("Campeón de barra fija");
        //Persona extiende todos los métodos/atributos a Deportista
        //Deportista hereda todos los métodos/atributos de Persona
        System.out.println(d1.getNombre()+" "+d1.getDeporte());
        //SOBRECARGA DINÁMICA
        p1.andar();
        d1.andar();
        //toString()
        System.out.println(p1);
        //super()
        Deportista d2 = new Deportista("Curling", "Niklas Edin");
        System.out.println(d2);
        
        //Polimorfismo
        Persona p3 = new Deportista("Abuelillo");
        p3.andar();
        
        ArrayList<Persona> personas = new ArrayList();
        
        for (Persona p : personas){
            p.andar();
        }
        
        //Igualdad HASHCODE y EQUALS
        //1º HASCODE
        System.out.println("---IGUALDAD---");
        Persona p12 = new Persona("Jose");
        Persona p13 = new Persona("Jose");
        System.out.println(p12==p13);
        System.out.println(p12==p12);
        System.out.println(p13==p13);
        System.out.println(p12.hashCode());
        System.out.println(p13.hashCode());
        
        if (p12.hashCode()==p13.hashCode()) {
            System.out.println("(HASHCODE)Son iguales");
        }
        if (p12.equals(p13)) {
            System.out.println("(EQUALS)Son iguales");
        }
    }
}
