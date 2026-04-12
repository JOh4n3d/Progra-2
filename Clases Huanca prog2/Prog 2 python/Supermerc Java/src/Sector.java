import java.util.Scanner;

public class Sector {
    private int nroProduc;
    private String nombre;
    private String[] nomProd = new String [50];
    private double[] precio = new double [50];
    
    public void leer() {
    	Scanner sc=new Scanner(System.in);
    	System.out.println("Nombre del sector: ");
    	this.nombre = sc.next();
    	System.out.println("Numero de productos: ");
    	this.nroProduc = sc.nextInt();
    	for(int i=0; i<this.nroProduc;i++){
            System.out.println("Nombre del producto: ");
            this.nomProd[i] = sc.next();
            System.out.println("Precio: ");
            this.precio[i] = sc.nextDouble();
        }
    }
   
    public void mostrar() {
        System.out.println("--------------------------------------");
        System.out.println("Sector: "+ this.nombre);
        System.out.println("Nro de productos: " + this.nroProduc);
        System.out.println("--------------------------------------");
        System.out.println("Productos:");
        for(int i=0; i<this.nroProduc;i++){
            System.out.println("Producto: "+this.nomProd[i]+ " ; Precio: "+this.precio[i]);
        }
    }
}