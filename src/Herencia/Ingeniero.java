/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Herencia;


public class Ingeniero extends Persona{
    private String pensamiento;
    
    public Ingeniero(String nombre) {
        super(nombre);
    }

    //Atributos
    
    
    //Constructores (sobrecarga)
    // Getters y setters
    public String getpensamiento() {
        return pensamiento;
    }

    public void setpensamiento(String deporte) {
        this.pensamiento = deporte;
    }
    
    //Métodos propios
    @Override
    public void andar() {
        System.out.println(getNombre()+"está andando a 2km/h");
    }

    @Override
    public String toString() {
        return "Deportista{nombre= " +super.getNombre()+ " deporte= " + pensamiento + '}';
    }
}
