/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controllers;


import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import modelo.CarritoCompra;
import modelo.Producto;
import modelo.Tienda;

/**
 * FXML Controller class
 *
 * @author Facun
 */
public class TiendaVentaController implements Initializable {
    private Tienda t;
    private CarritoCompra cp = new CarritoCompra();

    public Tienda getT() {
        return t;
        
    }

    public void setT(Tienda t) {
        this.t = t;
        actualizarTabla();
    }
    
    
    
    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, Double> colPrecio;

    @FXML
    private TableColumn<Producto, Integer> colStock;

    @FXML
    private ListView<String> lstCarrito;

    @FXML
    private TableView<Producto> tblProductos;

    @FXML
    private TextField txtCantidad;

    @FXML
    void btnAgregar(ActionEvent event) {
        
        Producto p = tblProductos.getSelectionModel().getSelectedItem();
        if(p==null ){
               alerta("sin Producto seleccionado"); 
               return;
        }
        if(txtCantidad.getText().isEmpty()){
            alerta("cantidad invalida");
            
        }
       try{
            int cantidad =Integer.parseInt( txtCantidad.getText());
        
        if(cp.agregarAlCarrito(p, cantidad )) {
            System.out.println("se agrego al carrito");
            lstCarrito.getItems().add(p.getNombre()+"****"+ cantidad);
        
        }else{
            Alert mensaje = new Alert(Alert.AlertType.ERROR);
                mensaje.setTitle("error");
                mensaje.setContentText("SIN STOCK ");
                mensaje.showAndWait();
    }
       }catch(RuntimeException e){
           
       }
      
        limpiarCampos();
        actualizarTabla();
    }
    
    public void alerta(String msj){
        Alert mensaje = new Alert(Alert.AlertType.ERROR);
                mensaje.setTitle("error");
                mensaje.setContentText(msj);
                mensaje.showAndWait();
    }
    

    @FXML
    void btnConfirmar(ActionEvent event) {
        
        cp.confirmarCompra();
        lstCarrito.getItems().clear();
        t.serializarLista();
        actualizarTabla();
    }
    
    public void limpiarCampos(){
        txtCantidad.setText("");
    }
    private void actualizarTabla(){
        tblProductos.getItems().clear();
        tblProductos.getItems().addAll(t.getListaProductos());
        tblProductos.refresh();
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
     colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
     colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));   
     colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));   

    }    
    
}
