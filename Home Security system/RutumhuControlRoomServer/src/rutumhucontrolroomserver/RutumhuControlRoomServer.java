
package rutumhucontrolroomserver;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;


public class RutumhuControlRoomServer {

   
    public static void main(String[] args) {
        
        
        
        ServerSocket serverSocket;
        Socket socket;
        String clientType;
        
        int userIn;
        boolean dispatch = false;
        String address = "No alarms";  
       
        
        
          try {
                serverSocket = new ServerSocket(4321);
                 System.out.println("Server is running ");
           
                 while(true){
     
            socket = serverSocket.accept();
            System.out.println("Client has connected ");
            
         
         DataInputStream fromClient = new  DataInputStream(socket.getInputStream());
         
         clientType = fromClient.readUTF(); 
         
         System.out.println("Client Type  " + clientType);
         
      DataOutputStream toClient = new  DataOutputStream (socket.getOutputStream());
         
            if ("Home".contentEquals(clientType) ){
                
                 
                 
             address = fromClient.readUTF();
                System.out.println("address " + address);
             
                    
userIn = JOptionPane.showConfirmDialog(
                        null,
                        "Must a guard be dispatched to the client?",
                        "Select one of the Options ",
                        JOptionPane.YES_NO_CANCEL_OPTION);                
             
             
             


if (userIn == JOptionPane.YES_OPTION)
{       dispatch = true; 
        toClient.writeUTF("Guard on his way");
        System.out.println("Guard on his way");





}else if(userIn == JOptionPane.NO_OPTION){
        dispatch = false;
        address = "No alarms";
        toClient.writeUTF("No Alarms");
}
        

            
            } else if ("Guard".equals(clientType)){
              
                toClient.writeUTF(address);
                
            if(!address.equals("No alarms")){
             String guardAction = fromClient.readUTF();  
           
                 if (!guardAction.equals("No action")) {
                     System.out.println(guardAction);
                 if (guardAction.contains("House is safe")) {
                 dispatch = false;
                 address = "No alarms";
                     System.out.println("system reset");
}
  }
  }
          
            }  
     socket.close();
     serverSocket.close();
        }
        } catch (IOException ex) {
            Logger.getLogger(RutumhuControlRoomServer.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
    }
}

    

