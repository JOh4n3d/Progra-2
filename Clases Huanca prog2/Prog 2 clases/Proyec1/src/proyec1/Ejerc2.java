/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyec1;

import java.util.Scanner;

/**
 *
 * @author HEBERT
 */
public class Ejerc2 {
    public static void main(String[] args) {
        // TODO code application logic here
        // determinar la mayor y menor edad
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int may=0;
        int men=150;
        int c=1;
        while (c<=n){
            int edad=sc.nextInt();
            c++;
            if (edad>may)
                may=edad;
            if (edad<men)
                men=edad;
        }
        System.out.println("mayor= "+may+ "; menor= "+men);
        
    }
}
