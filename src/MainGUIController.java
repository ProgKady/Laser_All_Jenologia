

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.DialogPane;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import org.controlsfx.control.Notifications;

/**
 * FXML Controller class
 *
 * @author ahmed.elkady
 */
public class MainGUIController implements Initializable {

    
    
    
    @FXML
    void datashowaction(MouseEvent event) throws IOException {
    
        Desktop desk=Desktop.getDesktop();
        desk.open(new File ("LaserDataShow.exe"));
        
    }

    @FXML
    void reportaction(MouseEvent event) throws IOException {

        
    Stage stg = new Stage();
    Parent root = FXMLLoader.<Parent>load(getClass().getResource("Productivity.fxml"));
    Scene sce = new Scene(root);
    stg.setTitle("Productivity");
    //stg.setResizable(false);
    stg.setScene(sce);
    stg.centerOnScreen();
    //stg.getIcons().add(new javafx.scene.image.Image(Main.class.getResourceAsStream(".png")));
    stg.show();
        
        
    }

    @FXML
    void serveraction(MouseEvent event) throws IOException {

      
        
        Desktop desk=Desktop.getDesktop();
        desk.open(new File ("Laser_Server.exe"));
        
        Notifications noti = Notifications.create();
        noti.title("Server Started!");
        noti.text("Congratulation, We started the server successfully!.");
        noti.position(Pos.CENTER);
        noti.showInformation();
        
//        Alert alert=new Alert (Alert.AlertType.INFORMATION);
//        alert.setTitle("Server Started");
//        alert.setHeaderText("Starting Server...");
//        alert.setContentText("We started the server successfully.");
//        alert.setResizable(false);
//        DialogPane dialogPane = alert.getDialogPane();
//        dialogPane.getStylesheets().add(
//      getClass().getResource("primer-light.css").toExternalForm());
//        alert.showAndWait();


        
    }
    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
       
        
        
        
        
        
    }    
    
}
