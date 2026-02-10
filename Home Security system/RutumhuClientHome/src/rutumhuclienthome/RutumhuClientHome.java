
package rutumhuclienthome;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;


public class RutumhuClientHome extends Application {

     int step = 0; 
    boolean armed = false;
      TextField txtAddress;

    public static void main(String[] args) {
       launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        
        Button btnAlarm = new Button("Armed");
        Button btnMove = new Button("Move");
       TextArea txtAddress = new TextArea("Symphony way 123");
        Button b1 = new Button("1");
        Button b2 = new Button("2");
        Button b3 = new Button("3");
        
       
        GridPane layout = new GridPane();
        
        layout.setHgap(10);
        layout.setVgap(10);


       layout.add(btnAlarm, 0, 0);
       layout.add(btnMove, 1, 0);
       layout.add(txtAddress, 2, 0, 3, 1);
       layout.add(b1, 0, 1);
       layout.add(b2, 1, 1);
       layout.add(b3, 2, 1);

       b1.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                 code(1) ;    
                
            }
        });
        b2.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
              
                
                 code(2) ;
                
            }
        });
        b3.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                
                 code(3) ;
                
            }
        });
        
  
        btnMove.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                if (armed){
                    sendAlarm();
                    
                }else{
                  
                    System.out.println("alarm not armed");   
                
                  }
                
                ;
            }
        });

        Scene scene = new Scene(layout, 520, 120);
        stage.setScene(scene);
        stage.setTitle("");
        stage.show();
    }

   public void code(int num) {
        int[]correct ={1,3,2};
        if (num ==correct[step]){
            
            step++;
       
        if (step == 3) {
            armed =! armed;
            step = 0;
        if(armed)
                System.out.println("alarm armed");
         else 
                System.out.println("alarm disarmed");
        }
    } else { 
            step = 0;
            System.out.println("Wrong code");
        }
   }

public void sendAlarm() {
        
        
            try{ 
                 Socket socket = new Socket("localhost", 4321); 
                    DataOutputStream toServer = new DataOutputStream(socket.getOutputStream());
                    DataInputStream fromServer = new DataInputStream(socket.getInputStream());
                    
                    toServer.writeUTF("Home");
                    toServer.writeUTF(txtAddress.getText());
                    
                    String response = fromServer.readUTF();
                    System.out.println("Control Room says" + response);
              
        } catch (IOException ex) {
            Logger.getLogger(RutumhuClientHome.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}


