package Ejercicio6II;

public class Videojuego {
	private String nombre, plataforma;
	private int cantJug;
	
	Videojuego(String nombre, String plataforma, int cantJug){
		this.nombre=nombre;
        this.plataforma=plataforma;
        this.cantJug=cantJug;
	}
	Videojuego(String nombre){
		this.nombre=nombre;
		this.plataforma="Play";
		this.cantJug=0;
	}
	public void agregarJugadores() {
		this.cantJug=this.cantJug+1;
	}
	public void agregarJugadores(int x) {
		this.cantJug=this.cantJug+x;
	}
	public void mostrar() {
		System.out.println("Videojuego");
		System.out.println(nombre+" | "+plataforma+" | "+cantJug);
	}
}
