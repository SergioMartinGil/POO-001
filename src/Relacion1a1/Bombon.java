/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Relacion1a1;


public class Bombon {
    private String color;
    private Chocolate chocolate;

    public Bombon() {
    }

    public Bombon(String color) {
        this.color = color;
    }

    public Bombon(String color, Chocolate chocolate) {
        this.color = color;
        this.chocolate = chocolate;
    }
    public Bombon(String color, String sabor, double precio){
        this.color = color;
        this.chocolate = new Chocolate(sabor, precio);
    }
    public Chocolate getChocolate() {
        return chocolate;
    }

    public void setChocolate(Chocolate chocolate) {
        this.chocolate = chocolate;
    }

    
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    public String getSabor(){
        return chocolate.getSabor();
    }
    public double getPrecio(){
        return chocolate.getPrecio();
    }
    public void setPrecio(double precio){
        this.chocolate.setPrecio(precio);
    }

    @Override
    public String toString() {
        return "Bombon{" + "color=" + color + ", sabor=" + chocolate.getSabor() + "precio=" +chocolate.getPrecio()+'}';
    }
    
}
