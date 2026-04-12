import java.util.Scanner;

public class Carrito {
	 private int codigo, nroProduc;
	    private String nomProd[] = new String [50];
	    private int cantidad[] = new int [50];
	    private double precio[] = new double [50];

	    public void leer(){
	        Scanner sc=new Scanner(System.in);
	        System.out.println("Codigo: ");
	        this.codigo = sc.nextInt();
	        System.out.println("Nro de Productos: ");
	        this.nroProduc = sc.nextInt();
	        for(int i=0; i<this.nroProduc;i++){
	            System.out.println("Nombre del producto: ");
	            this.nomProd[i] = sc.next();
	            System.out.println("Cantidad del producto: ");
	            this.cantidad[i] = sc.nextInt();
	            System.out.println("Precio: ");
	            this.precio[i] = sc.nextDouble();
	        }
	    }
	    public void mostrar(){
	        System.out.println("Codigo: "+this.codigo);
	        System.out.println("Nro de Productos: "+this.nroProduc);
	        for(int i=0; i<this.nroProduc;i++){
	            System.out.println("Producto: "+this.nomProd[i]+" ; Cantidad: "+this.cantidad[i]+" ; Precio: "+this.precio[i]);
	        }
	    }
	    public void mostrarPrecio(double x){
	        for(int i=0; i<this.nroProduc;i++){
	            if(this.precio[i]==(x))
	            {
	                System.out.println("El producto: "+this.nomProd[i]+" tiene un precio de Bs "+this.precio[i]);
	                return;
	            }System.out.println("No se encontro el producto");
	        }
	    }
	    public void verificarX(String x){
	        for(int i=0; i<this.nroProduc;i++){
	            if(this.nomProd[i].equals(x))
	            {
	                System.out.println("Existe");
	                return ;
	            }System.out.println("No existe");
	        }
	    }
	    public void mayorPrecio() {
	    	double max = this.precio[0];
	    	int indice = 0;
	        
	    	if (this.nroProduc == 0) {
	            System.out.println("El carrito está vacío.");
	            return;
	        }
	        
	        for (int i = 1; i < this.nroProduc; i++) {
	            if (this.precio[i] > max) {
	                max = this.precio[i];
	                indice = i;
	            }
	        }
	        System.out.println("El producto más caro es: " + nomProd[indice] + " con un precio de Bs " + max);
	    }
	    public void costoTotal() {
	    	double tot = 0;
	    	for(int i=0; i<this.nroProduc;i++){
	            double subtot = this.cantidad[i]*this.precio[i];
	            tot = tot + subtot;
	        }
	    	System.out.println("El costo es: Bs. " + tot);
	    }
}
