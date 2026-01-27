/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Relacion1a1;


public class Principal {
    public static void main(String[] args) {
        // Creamos Chocolat
        Chocolate c1 = new Chocolate("Chocolate con leche", 1.99);
        System.out.println(c1.getSabor());
        
        // Creamos un bombón
        Bombon b1 = new Bombon("Rojo");
        System.out.println(b1.getColor());
        
        b1.setChocolate(c1);
        System.out.println(b1.getChocolate().getPrecio());
        
        Bombon b2 = new Bombon("Verde", "Pistacho", 2.99);
        System.out.println(b2.getSabor());
        b2.setPrecio(4.99);
        System.out.println(b2.getPrecio());
    }
}
