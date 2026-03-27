package Ejercicio6II;
import java.util.*;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Videojuego V1=new Videojuego("Assasins","Xbox",0);
		Videojuego V2=new Videojuego("ThelastofusRemakeRemaster4k2026Edicion");
		
		V1.agregarJugadores();
		V1.mostrar();
		
		System.out.println("Ingrese cantidad de jugadores");
		Scanner sc=new Scanner(System.in);
		int cj_agregados=sc.nextInt();
		V2.agregarJugadores(cj_agregados);
		V2.mostrar();
	}

}
