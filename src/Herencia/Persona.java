/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Herencia;

import java.util.Objects;

public class Persona {
    private String nombre;
    
    //Constructores (sobrecarga)
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public Persona() {
    }
    
    // Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    //Métodos propios
    public void andar(){
        System.out.println(nombre+"está andando a 5km/h");
    }

    @Override
    public String toString() {
        return "Persona{" + "nombre=" + nombre + '}';
    }
/*
    @Override
    public boolean equals(Object obj) {
        //return super.equals(obj);
        Persona nueva = (Persona) obj;
        return nueva.getNombre().equals(this.nombre);
    }

    @Override
    public int hashCode() {
        //return super.hashCode();
        return nombre.hashCode();
    }
*/

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + Objects.hashCode(this.nombre);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Persona other = (Persona) obj;
        return Objects.equals(this.nombre, other.nombre);
    }
    
}
