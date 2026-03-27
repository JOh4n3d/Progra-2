import java.util.*;
public class Producto {
	private String nombre;
	private double precio;
	private int nroProductos;
	
	public Producto() {
		nombre="Coca";
		precio=10.5;
		nroProductos=10;
	}
	public Producto(String nombre, double precio, int nroProductos) {
		this.nombre=nombre;
		this.precio=precio;
		this.nroProductos=nroProductos;
	}
	public Producto(int x) {
		nombre="Pepsi";
		precio=12;
		nroProductos=x;
	}
	public double calcularTotal() {
		return (double)this.nroProductos* this.precio;
	}
	public double calcularTotal(double descuento) {
		return (double)this.nroProductos*this.precio-descuento;
	}
	public void mostrar() {
		System.out.println("---------Producto---------");
		System.out.println("Nombre: "+nombre+"| Precio: "+precio+"| Cantidad: "+nroProductos);
	}
	public void mostrar(int x) {
		System.out.println("Producto: "+nombre);
		System.out.println("TOTAL: "+calcularTotal());
	}
	public void modificarPrecio() {
		System.out.println("----Modificar precio----");
		this.precio=3.50;
	}
	public void modificarPrecio(double nuevoPrecio) {
		System.out.println("----Modificar precio 2----");
		this.precio=nuevoPrecio;
	}
}
