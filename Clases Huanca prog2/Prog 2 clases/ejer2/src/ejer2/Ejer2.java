/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejer2;

import java.util.Scanner;

/**
 *
 * @author HEBERT
 */
public class Ejer2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=1; i <= n ; i++){
            System.out.print(i+","+i+",0");
    
            if(i < n){
                System.out.print(",");
            }
        }
    }
    
}
