/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Termostato;

/**
 
 */
//import java.util.Scanner

public class Termostato {
private double temperaturaActual;
private double temperaturaObjetivo;

Termostato(){
    temperaturaActual = 20.0;
    temperaturaObjetivo = 22.0;
}
public Termostato(double temperaturaActual, double temperaturaObjetivo) {
        this.temperaturaActual = temperaturaActual;
        this.temperaturaObjetivo = temperaturaObjetivo;
    }
public double getTemperaturaActual(){
    return temperaturaActual;
}
public double getTemperaturaObjetivo(){
    return temperaturaObjetivo;
}
public void setTemperaturaObjetivo(double temperaturaObjetivo) {
        this.temperaturaObjetivo = temperaturaObjetivo;
    }
public void subirTemperatura(double grados){
    if (grados > 0) {
        temperaturaActual += grados;
    }
}
public void bajarTemperatura(double grados){
    if (grados > 0) {
        temperaturaActual -= grados;
    }
}
public boolean estaEnObjetivo(double grados){
    if (temperaturaActual >= temperaturaObjetivo) {
        return true;
    } else {
        return false;
    }
}
@Override
    public String toString() {
        return "Termostato{" + "Temperatura actual=" + temperaturaActual + ", Temperatura objetivo=" + temperaturaObjetivo + "}";
    }
    public String mostrarInfo() {
        return "Termostato{" + "Temperatura actual=" + temperaturaActual + ", Temperatura objetivo=" + temperaturaObjetivo + "}";
    }
}
