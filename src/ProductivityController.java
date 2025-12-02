

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXDatePicker;
import com.jfoenix.controls.JFXTextArea;
import com.jfoenix.controls.JFXTextField;
import com.jfoenix.controls.JFXTimePicker;
import java.awt.Desktop;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URL;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DialogPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;
import javafx.stage.FileChooser;
import javafx.util.Callback;
import javafx.util.Duration;
import javafx.util.StringConverter;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.controlsfx.control.Notifications;
import org.controlsfx.control.table.TableFilter;

/**
 * FXML Controller class
 *
 * @author ahmed.elkady
 */
public class ProductivityController implements Initializable {

    Connection conn_read=null;
    ResultSet rs_read=null;
    PreparedStatement pst_read=null;
    
    
    @FXML
    private JFXTextField mno;

    @FXML
    private JFXDatePicker datefrom;

    @FXML
    private JFXDatePicker dateto;

    @FXML
    private JFXTextField timefrom;

    @FXML
    private JFXTextField timeto;

    @FXML
    private JFXButton getreport;

    @FXML
    private JFXButton exporttoexcel;

    @FXML
    private TableView<String> table;
    
     @FXML
    private ComboBox<String> order;
     
     @FXML
    private JFXTextField clickme;

     @FXML
    private JFXTextArea areaa;
     
     @FXML
    private JFXButton chart;
     
     public static String dodo;

     
     
     
     
     
    @FXML
    void chartaction(ActionEvent event) throws IOException {

        JFXTextField da=new JFXTextField ();
        da.setStyle("-fx-font-weight:bold;");
        da.setPromptText("Write Day");
        da.setAlignment(Pos.CENTER);
        
        ComboBox the=new ComboBox ();
        the.setPromptText("Choose One");
        the.getItems().addAll("dark1","dark2","light1","light2");
        
        ComboBox typ=new ComboBox ();
        typ.setPromptText("Choose One");
        typ.getItems().addAll("line","pie","area","bar","column","spline");
        
        VBox vboxy=new VBox ();
        vboxy.setSpacing(20);
        vboxy.getChildren().addAll(da,the,typ);
        
      Alert alert2 = new Alert(Alert.AlertType.INFORMATION);
      alert2.setTitle("Fill Me Please");
      alert2.setHeaderText("Please be careful, these info are important.");
      alert2.setContentText("Hello, Please tell me: What are your options?.");
      alert2.setGraphic(vboxy);
      alert2.setResizable(false);
      DialogPane dialogPane2 = alert2.getDialogPane();
      dialogPane2.getStylesheets().add(
    getClass().getResource("primer-dark.css").toExternalForm());
      Optional<ButtonType> option2 = alert2.showAndWait();
      if (option2.get() == null) {}
      
     
      else if (option2.get() == ButtonType.OK) {
          
      }
          if (the.getSelectionModel().getSelectedItem()==null&&typ.getSelectionModel().getSelectedItem()==null) {
              Notifications noti = Notifications.create();
              noti.title("Fatal Error!");
              noti.text("We Can't continue, Please choose one option.");
              noti.position(Pos.CENTER);
              noti.hideAfter(Duration.seconds(3));
              noti.showError();
          }
          else {
              
              String theme=the.getSelectionModel().getSelectedItem().toString();
              String type=typ.getSelectionModel().getSelectedItem().toString();
              
              String day=da.getText();
              
//   Calendar cal1 = Calendar.getInstance();
//   DateFormat dateFormat1 = new SimpleDateFormat("dd");
//   cal1.add(Calendar.DATE, -2);
//   String day=dateFormat1.format(cal1.getTime());
//   System.out.println(day);
   
   Calendar cal2 = Calendar.getInstance();
   DateFormat dateFormat2 = new SimpleDateFormat("MM");
   String month=dateFormat2.format(cal2.getTime());
   //System.out.println(month);
   
   Calendar cal3 = Calendar.getInstance();
   DateFormat dateFormat3 = new SimpleDateFormat("yyyy");
   String year=dateFormat3.format(cal3.getTime());
   //System.out.println(year);
   
   //////////////////////Get data////////////////////////
   int hhh=Integer.parseInt(day)+1;
   String sdaa=Integer.toString(hhh);
   String dayfromm=year+"-"+month+"-"+day;  //Date from
   String daytoo=year+"-"+month+"-"+sdaa;  //Date to
   
   String timfrom=timefrom.getText();  //Time from
   String timto=timeto.getText();  //Time to
        
   String ordery=order.getSelectionModel().getSelectedItem().toString();   //Order
   
   String machno=mno.getText();  //Machine No
   
   areaa.clear();
   
   //dodo
   
   try{
                  
            String sql ="SELECT Model, Unit FROM Production WHERE Machine_Number='"+machno+"' AND ("+ordery+") BETWEEN ('"+dayfromm+"') AND ('"+daytoo+"')";
            pst_read=conn_read.prepareStatement(sql);  
            rs_read=pst_read.executeQuery();
            
            while (rs_read.next()) {
                
                String modo=rs_read.getString("Model");
                String uno=rs_read.getString("Unit");
                
                areaa.appendText("{ x: "+modo+", y: "+uno+" },"+"\n");
                
            }
            
          
            
            
   }
   
   catch(Exception e){
        }
        finally {
            
            try{ 
                rs_read.close();
                rs_read.close();
            }
            catch(Exception e){
                
            }
         }
   
   
   
   ///////////////////////////////////////////////////////
   
              
              String code="<!DOCTYPE HTML>\n" +
"<html>\n" +
"<head>\n" +
"<title>Kadysoft Ltd - Ahmed Elkady</title>  \n" +
"<meta charset=\"UTF-8\">\n" +
"\n" +
"\n" +
"\n" +
"<script>\n" +
"\n" +
"\n" +
"window.onload = function () {\n" +
"\n" +
"var chart = new CanvasJS.Chart(\"chartContainer\", {\n" +
"\n" +
"\n" +
"\n" +
"	theme: \""+theme+"\", // \"light1\", \"light2\", \"dark1\", \"dark2\"\n" +
"	animationEnabled: true,\n" +
"	\n" +
"	\n" +
"	\n" +
"	\n" +
"	title:{\n" +
"		text: \"Machine "+machno+" Productivity Chart In "+dayfromm+"\"   \n" +
"	},\n" +
"	\n" +
"	\n" +
"	\n" +
"	\n" +
"	\n" +
"	axisX: {\n" +
"		interval: 1,\n" +
"		title: \"Date - By Kadysoft Ltd.\",\n" +
"		intervalType: \"month\",\n" +
"		valueFormatString: \"DD MMM YYYY\"\n" +
"	},\n" +
"	axisY:{\n" +
"		title: \"Units\",\n" +
"		valueFormatString: \"#0\"\n" +
"	},\n" +
"	\n" +
"	\n" +
"	\n" +
"	\n" +
"	\n" +
"	\n" +
"	data: [{        \n" +
"		type: \""+type+"\",\n" +
"		markerSize: 12,\n" +
"		xValueFormatString: \"DD MMMM YYYY \",\n" +
"		yValueFormatString: \"###.#\",\n" +
"		dataPoints: [\n" +
"        \n" +
"			"+areaa.getText()+"\n" +
"			\n" +
"			\n" +
"		]\n" +
"	}]\n" +
"});\n" +
"\n" +
"\n" +
"chart.render();\n" +
"}\n" +
"\n" +
"\n" +
"</script>\n" +
"\n" +
"\n" +
"\n" +
"</head>\n" +
"<body>\n" +
"<div id=\"chartContainer\" style=\"height: 370px; max-width: 920px; margin: 0px auto;\"></div>\n" +
"<script src=\"canvasjs.min.js\"></script>\n" +
"</body>\n" +
"</html>";
             
              
        PrintWriter pw=new PrintWriter (new FileWriter ("Chart.html"));
        pw.println(code);
        pw.close();
        
        //Show Alert
        
        //////////////////////////////////////Web View Alert ///////////////////////////////
        WebView webview=new WebView ();
        webview.setMinSize(1200, 600);
        URI uri = Paths.get("Chart.html").toAbsolutePath().toUri();
        webview.getEngine().load(uri.toString());
        Alert alo = new Alert(Alert.AlertType.INFORMATION);
        alo.setTitle("Preview a chart");
        alo.setGraphic(webview);
        alo.setResizable(false);
        DialogPane dialogPane = alo.getDialogPane();
        dialogPane.getStylesheets().add(
      getClass().getResource("primer-dark.css").toExternalForm());
        alo.showAndWait();
        ////////////////////////////////////////////////////////////////////////////////////
        
              
              
              
              
          }      
          
        
        
        
    }
     
     
     
     
     @FXML
    void cleartableaction(ActionEvent event) {

        
        
        table.getColumns().clear();
        
        
    }
    
    
    
    @FXML
    void deleteallaction(ActionEvent event) throws SQLException {

        
      String sql = "delete * from Production";
      pst_read = conn_read.prepareStatement(sql);
      pst_read.execute();
        
      
      getreport.fire();
     
        
    }
     
     
     
    @FXML
    void clickmeaction(MouseEvent event) {

       double total=0.0;   
       for (int i= 0;i<table.getItems().size();i++){
       total = total+Double.valueOf(String.valueOf(table.getColumns().get(5).getCellObservableValue(i).getValue()));
       }
       clickme.setText(Double.toString(total));
        
        
    }


    
    
    @FXML
    void exporttoexcelaction(ActionEvent event) throws FileNotFoundException, IOException {

               
           /////////////////////////////////////////////////////////////////////////
        
        Workbook workbook = new HSSFWorkbook();
        Sheet spreadsheet = workbook.createSheet("Laser_Productivity_By_Kadysoft");

        Row row = spreadsheet.createRow(0);

        for (int j = 0; j < table.getColumns().size(); j++) {
            row.createCell(j).setCellValue(table.getColumns().get(j).getText());
        }

        for (int i = 0; i < table.getItems().size(); i++) {
            row = spreadsheet.createRow(i + 1);
            for (int j = 0; j < table.getColumns().size(); j++) {
                if(table.getColumns().get(j).getCellData(i) != null) { 
                    row.createCell(j).setCellValue(table.getColumns().get(j).getCellData(i).toString()); 
                }
                else {
                    row.createCell(j).setCellValue("");
                }   
            }
        }

        FileChooser dialog = new FileChooser();
        dialog.setInitialDirectory(new File(System.getProperty("user.home")+"\\Desktop"));
        dialog.setInitialFileName("Laser_Productivity_By_Kadysoft");
        dialog.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel Files", new String[] { "*.xls" }));
        File dialogResult = dialog.showSaveDialog(null);
        String filePath = dialogResult.getAbsolutePath().toString();
        FileOutputStream fileOut = new FileOutputStream(filePath);
        workbook.write(fileOut);
        fileOut.close();
        Desktop desk=Desktop.getDesktop();
        desk.open(new File (filePath));
        
        /////////////////////////////////////////////////////////////////////////
        
        
    }

    @FXML
    void getreportaction(ActionEvent event) {

        String machno=mno.getText();
        
        String datfrom=datefrom.getEditor().getText();
        String datto=dateto.getEditor().getText();
        
        String timfrom=timefrom.getText();
        String timto=timeto.getText();
        
        String ordery=order.getSelectionModel().getSelectedItem().toString();
        
        if (machno.isEmpty()&&datfrom.isEmpty()&&datto.isEmpty()&&timfrom.isEmpty()&&timto.isEmpty()) {
            
        //Preview All.....
            
        table.getColumns().clear();
        ////////////////////////////////////////////////////////////////////
        ObservableList <ObservableList> data;
        data=FXCollections.observableArrayList();
        ////////////////////////////////////////////////////////////////////
         try{
            String sql ="select * from Production";
            pst_read=conn_read.prepareStatement(sql);  
            rs_read=pst_read.executeQuery();   
        ///////////////////////////////////////////////////////////////  
        for (int i=0;i<rs_read.getMetaData().getColumnCount();i++) {
            final int j=i;
            TableColumn col=new TableColumn(rs_read.getMetaData().getColumnName(i+1));
            col.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<ObservableList,String>,ObservableValue<String>>(){
                public ObservableValue<String> call(TableColumn.CellDataFeatures<ObservableList, String> param) {
                     return new SimpleStringProperty(param.getValue().get(j).toString()); 
                } 
            });
            table.getColumns().addAll(col);  
        }
        while (rs_read.next()) {
            ObservableList<String> row=FXCollections.observableArrayList();
            for (int i=1;i<=rs_read.getMetaData().getColumnCount();i++) {
            row.add(rs_read.getString(i));
            }
            data.add(row);
        }
        table.setItems((ObservableList)data);
       ////////////////////////////////////////////////////////////////  
        }catch(Exception e){
        // JOptionPane.showMessageDialog(null, e);
        }
        finally {   
            try{
                rs_read.close();
                pst_read.close();
                //conn_read.close();
            }
            catch(Exception e){    
            }
         } 
          TableFilter filter = new TableFilter(table);
           
        }
        
        
        else {
            
            //Filter then preview.......
            
               try{
                  
            String sql ="SELECT * FROM Production WHERE Machine_Number='"+machno+"' AND ("+ordery+") BETWEEN ('"+datfrom+"') AND ('"+datto+"')";
            pst_read=conn_read.prepareStatement(sql);  
            rs_read=pst_read.executeQuery();
            
            
        table.getColumns().clear();
        
        ////////////////////////////////////////////////////////////////////
        ObservableList <ObservableList> data;
        data=FXCollections.observableArrayList();
        ////////////////////////////////////////////////////////////////////
        
          ///////////////////////////////////////////////////////////////
            
        for (int i=0;i<rs_read.getMetaData().getColumnCount();i++) {
            final int j=i;
            TableColumn col=new TableColumn(rs_read.getMetaData().getColumnName(i+1));
            col.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<ObservableList,String>,ObservableValue<String>>(){
                
                public ObservableValue<String> call(TableColumn.CellDataFeatures<ObservableList, String> param) {
                     return new SimpleStringProperty(param.getValue().get(j).toString());
                     
                }
                
            });
            table.getColumns().addAll(col);
            
            
        }
        
        //While getting info
        
        while (rs_read.next()) {
            ObservableList<String> row=FXCollections.observableArrayList();
            for (int i=1;i<=rs_read.getMetaData().getColumnCount();i++) {
                row.add(rs_read.getString(i));
            }
            data.add(row);
            
        }
        
        table.setItems((ObservableList)data);
          
       ////////////////////////////////////////////////////////////////
            
            }catch(Exception e){
      //      JOptionPane.showMessageDialog(null, e);
        }
        finally {
            
            try{ 
                rs_read.close();
                rs_read.close();
            }
            catch(Exception e){
                
            }
         }
              
                TableFilter filter = new TableFilter(table);
              
              
              /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
        
            
            
            
        }
        
        
    }

    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        conn_read=db_writer.java_db();
        //StringConverter<LocalTime> defaultConverter = new LocalTimeStringConverter(FormatStyle.FULL, Locale.ENGLISH);
        //timefrom.setIs24HourView(true);
        //timefrom.setConverter(defaultConverter);
        //timeto.setIs24HourView(true);
        //timeto.setConverter(defaultConverter);
        
        order.getItems().addAll("Init_Date","End_Date");
        order.getSelectionModel().select(0);
        
    
    

        
 datefrom.setConverter(new StringConverter<LocalDate>() {
 String pattern = "yyyy-MM-dd";
 DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(pattern);

 {
     datefrom.setPromptText(pattern.toLowerCase());
 }

 @Override public String toString(LocalDate date) {
     if (date != null) {
         return dateFormatter.format(date);
     } else {
         return "";
     }
 }

 @Override public LocalDate fromString(String string) {
     if (string != null && !string.isEmpty()) {
         return LocalDate.parse(string, dateFormatter);
     } else {
         return null;
     }
 }
});
        
        
        
 dateto.setConverter(new StringConverter<LocalDate>() {
 String pattern = "yyyy-MM-dd";
 DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(pattern);

 {
     dateto.setPromptText(pattern.toLowerCase());
 }

 @Override public String toString(LocalDate date) {
     if (date != null) {
         return dateFormatter.format(date);
     } else {
         return "";
     }
 }

 @Override public LocalDate fromString(String string) {
     if (string != null && !string.isEmpty()) {
         return LocalDate.parse(string, dateFormatter);
     } else {
         return null;
     }
 }
}); 
        
       
   Calendar call = Calendar.getInstance();
   DateFormat dateFormatt = new SimpleDateFormat("yyyy-MM-dd");
   String vsww=dateFormatt.format(call.getTime());
   dateto.getEditor().setText(vsww);
    
    
   Calendar cal = Calendar.getInstance();
   DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
   cal.add(Calendar.DATE, -1);
   String vsw=dateFormat.format(cal.getTime());
   datefrom.getEditor().setText(vsw);


 
        
       getreport.fire();
       
       
       
       
       
        
        
    }    
    
}
