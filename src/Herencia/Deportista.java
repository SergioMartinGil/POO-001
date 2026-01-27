/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Herencia;

public class Deportista extends Persona{
    //Atributos
    private String deporte;
    
    //Constructores (sobrecarga)
    public Deportista(String nombre) {
        super(nombre);
    }

    public Deportista() {
    }

    public Deportista(String deporte, String nombre) {
        super(nombre);
        this.deporte = deporte;
    }
    
    // Getters y setters
    public String getDeporte() {
        return deporte;
    }

    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }
    
    //Métodos propios
    @Override
    public void andar() {
        System.out.println(getNombre()+" está andando a 8km/h");
    }

    @Override
    public String toString() {
        return "Deportista{nombre= " +super.getNombre()+ " deporte= " + deporte + '}';
    }
}
