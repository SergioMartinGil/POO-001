/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Reloj;


public class Hora {
    private int horas;
    private int minutos;
    
    public Hora() {
        horas = 0;
        minutos = 0;
    }

    public Hora(int horas, int minutos) {
        this.horas = horas;
        this.minutos = minutos;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
     if (horas > 23){
         this.horas = 0;
     }else{
         this.horas = horas;
     }
    }

    public int getMinutos() {
        return minutos;
    }

    public void setMinutos(int minutos) {
        if (minutos > 59){
         this.minutos = 0;
         setHoras(horas+1);
         if(this.horas == 24){
             horas = 0;
         }
     }else{
         this.minutos = minutos;
     }
    }
    public void inc(){
        setMinutos(minutos+1);
    }

    @Override
    public String toString() {
        return + horas +":"+ minutos;
    }
    
    
}
