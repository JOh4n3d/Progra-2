import java.util.*;

public class Main {

	public static void main(String[] args) {
		String pnom;
		double x;
		Scanner sc=new Scanner(System.in);
		
        Carrito c1=new Carrito();
		System.out.println("-------------------------------------------------");
        c1.leer();
        c1.mostrar();
        
        System.out.println("-------------------------------------------------");
        System.out.println("Que productos con precio x desea saber?: ");
        x = sc.nextDouble();
        c1.mostrarPrecio(x);
        
        System.out.println("-------------------------------------------------");
        System.out.println("Que producto desea buscar?: ");
        pnom = sc.next();
        c1.verificarX(pnom);
        
        System.out.println("-------------------------------------------------");
        c1.mayorPrecio();
        
        System.out.println("-------------------------------------------------");
        c1.costoTotal();
        
        Sector s1=new Sector();
        s1.leer();
        s1.mostrar();
    }

}
