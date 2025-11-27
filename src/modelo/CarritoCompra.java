/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Utils.ManejoArchivos;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Facun
 */
public class CarritoCompra {
    private ManejoArchivos ma = new ManejoArchivos();
    private List<Producto> carrito;

    public CarritoCompra() {
        carrito = new ArrayList<>();
       
        
    }
    
    public boolean agregarAlCarrito(Producto p,int cantidad){
         
        if((p.getStock() - cantidad)>=0){
        carrito.add(p);
        p.setStock(p.getStock()-cantidad);
        return true;
        }
        return false;
    }
    
    
    
    public double CalcularPrecio(){
        double totales = 0;
        if(carrito !=null){
        for (Producto p : carrito) {
            totales += p.getPrecio();
        }
        }
        return totales;
    }
    
    public void confirmarCompra(){
          ma.limpiarArchivo("ticket.txt");
         double total = CalcularPrecio();
         if(total != 0){
         ma.escribirArchivo("ticket.txt", "TICKET DE COMPRA");
        for (Producto p : carrito) {
            ma.escribirArchivo("ticket.txt", p.getNombre() + "  $" + p.getPrecio());
        }
        ma.escribirArchivo("ticket.txt", "TOTAL A PAGAR = $" + total);
        carrito.clear();
             System.out.println("ticket listo");
        
        }
        
}

    public List<Producto> getCarrito() {
        return carrito;
    }

    public void setCarrito(List<Producto> carrito) {
        this.carrito = carrito;
    }
    
}
