/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clase25;

import java.util.Scanner;

/**
 *
 * @author HEBERT
 */
public class Herramienta {
    private String nombre, material ;
    private int cantidad;
    
    public void leer() {
        Scanner sc=new Scanner(System.in);
        nombre=sc.next();
        material=sc.next();
        cantidad=sc.nextInt();
    }
    public void mostrar() {
        System.out.println(nombre+" "+" "+material+" "+cantidad);
    }
}
