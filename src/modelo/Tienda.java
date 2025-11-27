/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import Utils.Serializacion;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Facun
 */
public class Tienda {
    Serializacion s;
    List<Producto> listaProductos;

    public Tienda() {
        s = new Serializacion();
   listaProductos = new ArrayList<>();
  listaProductos =s.deserializarObjeto("productos.dat", listaProductos);
    }

    public List<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(List<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }
    
    public void serializarLista(){
        s.serializarObjeto("productos.dat", listaProductos);
    }
}
