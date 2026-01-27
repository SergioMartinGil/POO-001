/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Relacion1aN;

import Relacion1a1.Bombon;
import java.util.ArrayList;


public class Caja {
    private String material;
    
    // Tenemos muchos bombones... tipo de dato homogeneo
    private ArrayList<Bombon> bombones;
    // Modificamos para un uso concreto,
    // creo una caja, instancio el ArrayList
    public Caja() {
        bombones = new ArrayList<>();
    }
    public Caja(String material) {
        this.material = material;
        bombones = new ArrayList<>();
    }     
    
    // Creamos el constructor con el nuevo atributo
    // Este me sobra... no me gusta pasar el ArrayList
    
    /*
    public Caja(String material, ArrayList<Bombon> bombones) {
        this.material = material;
        this.bombones = bombones;
    }
    */

    public Caja(String material, ArrayList<Bombon> bombones) {
        this.material = material;
        this.bombones = bombones;
    }

    public ArrayList<Bombon> getBombones() {
        return bombones;
    }

    public void setBombones(ArrayList<Bombon> bombones) {
        this.bombones = bombones;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
    
    public void addBombon(Bombon bombon){
     bombones.add(bombon);   
    }
    
    public void addBombon(String color, String sabor, double precio){
        Bombon b = new Bombon(color, sabor, precio);
        bombones.add(b);
    }

    @Override
    public String toString() {
        return "Caja{" + "material=" + material + ", bombones=" + bombones + '}';
    }
    
}
