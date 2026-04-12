package proyec1;
import java.util.*;

public class Proyec1 {

    public static void main(String[] args) {
        // TODO code application logic here
        //ingresar o introducir n edades y calcular el promedio de las n edades
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int s=0;
        for(int i=1 ; i<=n ; i++){
            int edad=sc.nextInt();
            s=s+edad;
        }
        System.out.println("Promedio = "+s/n);
    }
    
}
