/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Relacion1a1;

public class Chocolate {

    private String sabor;
    private double precio;

    // Contructores

    public Chocolate() {
    }

    public Chocolate(String sabor, double precio) {
        this.sabor = sabor;
        this.precio = precio;
    }
    
    // Getters y Setters

    public String getSabor() {
        return sabor;
    }

    public void setSabor(String sabor) {
        this.sabor = sabor;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Chocolate{" + "sabor=" + sabor + ", precio=" + precio + '}';
    }
    
}
