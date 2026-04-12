/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supermercado;

/**
 *
 * @author HEBERT
 */
public class Sector {
    //nombre, nro produc, nomProd[100], precio[100]
    private int nroProduc;
    private String nombre;
    private String[] nomProd;
    private double[] precio;
    
    public Sector(String nombre){
        this.nombre = nombre;
        this.nroProduc = 0;
        this.nomProd = new String[50];
        this.precio= new double[50];
    }
    
    public void agregarP(String nomP, double price){
        if (nroProduc < 50) {
            nomProd[nroProduc] = nombre;
            precio[nroProduc] = price;
        }else {
            System.out.println("Sector lleno");
        }
    }
}
