/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyec1;

import java.util.*;

/**
 *
 * @author HEBERT
 */
public class ejer3 {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    for (int i=1; i <= n ; i++){
        System.out.print(i+","+i+".0");
    
        if(i < n){
            System.out.print(",");
        }
    }
}
        

