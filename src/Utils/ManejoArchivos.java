/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


/**
 *
 * @author Facun
 */
public class ManejoArchivos {
    
    
    
    
    
    
    
    
    public void crearArchivo(String nombreArchivo){
        PrintWriter salida = null;
        try {
            File archivo = new File(nombreArchivo);
            salida = new PrintWriter(archivo); 
        } catch (FileNotFoundException ex) {
            System.getLogger(ManejoArchivos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            salida.close();
        }
        
        
        
        
   
         
        
        
    }
    public void escribirArchivo(String nombreArchivo,String texto){
        BufferedWriter bw = null;   
        try {
            File archivo = new File(nombreArchivo);  
            FileWriter fw = new  FileWriter(archivo,true); 
            bw = new BufferedWriter(fw); 
             bw.write(texto); 
             bw.newLine(); 
             bw.flush(); 
            
        } catch (FileNotFoundException ex) {
            System.getLogger(ManejoArchivos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(ManejoArchivos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            if(bw!=null)
            try {
                bw.close(); //CIERRO LA CONEXION CON EL ARCHIVO.
            } catch (IOException ex) {
                System.getLogger(ManejoArchivos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        
    }
    public void leerArchivo(String nombreArchivo){
        BufferedReader entrada = null;
        try {
            File archivo = new File(nombreArchivo);
            
            entrada = new BufferedReader(new FileReader(archivo));   
            String lectura = entrada.readLine();   
            while(lectura != null){ 
            System.out.println(lectura);
            lectura = entrada.readLine();
             
            }
            
            
            
        } catch (FileNotFoundException ex) {
            System.getLogger(ManejoArchivos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (IOException ex) {
            System.getLogger(ManejoArchivos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            try {
                entrada.close();
            } catch (IOException ex) {
                System.getLogger(ManejoArchivos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        
        
         
    }
    public void limpiarArchivo(String nombreArchivo) {
    try (PrintWriter salida = new PrintWriter(nombreArchivo)) {
        
    } catch (IOException ex) {
        System.getLogger(ManejoArchivos.class.getName())
              .log(System.Logger.Level.ERROR, (String) null, ex);
    }
}

    
    
    
    
}
