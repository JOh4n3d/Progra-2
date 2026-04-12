/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clase25;
import java.util.*;
public class Tomate {
    
    private String variedad, tamaño ;
    private int precio;
    
    public void leer() {
        Scanner sc=new Scanner(System.in);
        variedad=sc.next();
        tamaño=sc.next();
        precio=sc.nextInt();
    }
    public void mostrar() {
        System.out.println(variedad+" "+" "+tamaño+" "+precio);
    }
}
