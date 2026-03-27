import java.util.*;
public class Main {
//ejercicio 2II
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Producto p1=new Producto("Coca",9.90,10);
		p1.mostrar();
		
		//inciso b)
		System.out.println(p1.calcularTotal());
		System.out.println(p1.calcularTotal(10.5));
		
		//inciso c:
		p1.mostrar();
		p1.mostrar(0);
		
		//inciso d:
		p1.modificarPrecio();
		p1.mostrar();
		
		p1.modificarPrecio(8.60);
		p1.mostrar();
	}

}
