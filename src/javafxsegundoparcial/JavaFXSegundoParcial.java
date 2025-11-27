/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javafxsegundoparcial;

import Utils.Path;
import controllers.TiendaVentaController;
import java.nio.file.Paths;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import modelo.Tienda;

/**
 *
 * @author Facun
 */
public class JavaFXSegundoParcial extends Application {

     public static JavaFXSegundoParcial app;
    private Tienda t;
    private TiendaVentaController controllerTienda;
    
    public static void main(String[] args) {
        launch(args);
    
}

    @Override
    public void start(Stage stage) throws Exception {
       
        app = this;
     FXMLLoader loader = new FXMLLoader(getClass().getResource(Path.VistaTienda));
     AnchorPane pane = loader.load();
        
        controllerTienda = loader.getController();
      
        try{
        t = new Tienda(); 
        controllerTienda.setT(t);
        }catch(Exception e){
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("error");
                alerta.setContentText("algo ha salido mal, compruebe sus archivos");
                alerta.showAndWait();
            
        }
        
        Scene scene = new Scene(pane);
        stage.setScene(scene);
        stage.show();
    }
}
