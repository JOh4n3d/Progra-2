/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supermercado;
import java.util.*;

public class Carrito{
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
            System.out.println("Producto: ");
            System.out.println(this.nomProd[i]+" "+this.cantidad[i]+" "+this.precio[i]);
        }
    }
    public void mostrarPrecio(String x){
        for(int i=0; i<this.nroProduc;i++){
            if(this.nomProd[i].equals(x))
            {
                System.out.println("El producto "+x+" tiene un precio de Bs "+this.precio);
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
            }System.out.println("No se encontro el producto");
        }
    }
}
