/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Relacion1aN;

import Relacion1a1.Bombon;
import java.util.ArrayList;


public class Principal {
    public static void main(String[] args) {
        // Contruimos un acaja
        Caja c1 = new Caja("Cartón");
        System.out.println(c1.getMaterial());
        c1.addBombon("Rojo", "Chocolate con leche", 1.99);
        c1.addBombon("Verde", "Pistacho", 2.99);
        
        Bombon bombonJPA = new Bombon("Negro", "Chocolate negro", 3.99);
        c1.addBombon(bombonJPA);
        
        System.out.println(c1);
        
        
        
        /*
        // Trabajmos con la clase... mal
        // Creamos dos bombones
        Bombon b1 = new Bombon("Rojo", "Chocolate con leche", 1.99);
        Bombon b2 = new Bombon("Verde", "Pistacho", 2.99);
        
        // Creamos el ArrayList de los bombones
        ArrayList<Bombon> bbnes = new ArrayList<>();
        bbnes.add(b1);
        bbnes.add(b2);
        
        // Le asociamos el ArrayList con setBombones
        c1.setBombones(bbnes);
        
        // Ya tenemos la clase contruida...
        
        // Si quiero añadir un bombón nuevo
        Bombon b3 = new Bombon("Negro", "Chocolate negro", 3.99);
        System.out.println("Sabor de los bombones:");
        c1.getBombones().add(b3);
        for (Bombon bombone : c1.getBombones()) {
            System.out.println(bombone.getSabor());
        }
        */
    }
}
