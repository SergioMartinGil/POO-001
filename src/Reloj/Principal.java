/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Reloj;


public class Principal {
    public static void main(String[] args) throws InterruptedException {
        Hora h1 = new Hora(11, 30);
        for (int i = 0; i <= 40; i++) {
            h1.inc();
        }
        System.out.println(h1);
        
        for (int i = 0; i <= 300; i++) {
            h1.inc();
            Thread.sleep(1000);
            System.out.println(h1);
        }
    }
}
