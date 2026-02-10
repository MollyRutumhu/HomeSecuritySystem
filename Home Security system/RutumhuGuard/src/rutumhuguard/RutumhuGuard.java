package rutumhuguard;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;



public class RutumhuGuard extends JFrame {

 static JLabel label1 = new JLabel();
 static JButton btn1 = new JButton();
  static JButton btn2 = new JButton();
   static int phase = 0;
     
 
  
    
 static String address = "No alarms"; 
    public RutumhuGuard() {

  
        setVisible(true);
        setSize(350,150);
        setTitle("Guard");
        
        label1 = new JLabel("No alarms");
         label1.setBounds(20, 20, 200, 25);
         
         btn1.setBounds(220, 20, 100, 25);
         btn1.setVisible(false);
        
         btn2.setBounds(220, 20, 120, 25);
         btn2.setVisible(false);
    
 
       
            
          add(label1);
          add(btn1);
          add(btn2);      
             
             
    }
  

    public void toServerandButtons() {
        
 
     Socket socket;
      try {
          socket = new Socket("localhost" , 4321);
      DataOutputStream toServer = new  DataOutputStream(socket.getOutputStream());
      DataInputStream fromServer = new  DataInputStream(socket.getInputStream());
      
      toServer.writeUTF("Guard");
      address = fromServer.readUTF();
      label1.setText(address);
      
      if(address.equals("No alarms")){
          
          btn1.setVisible(false);
           btn2.setVisible(false);
           toServer.writeUTF("No action");
          
      } else{
          btn1.setVisible(true);
          System.out.println("address" );
          btn1.setText("on my way");
         
      }
      socket.close();
      
      
      }catch (IOException ex) {
          Logger.getLogger(RutumhuGuard.class.getName()).log(Level.SEVERE, null, ex);
      }
    }

   

   public static void nextPhase() {
        if (phase == 0) {
            btn1.setVisible(true);
            btn1.setText("On my way");
        
        } else if (phase == 1) {
             btn1.setVisible(true);
            btn1.setText("arrived");
            
            btn1.addActionListener(new ActionListener() {
                 @Override
                 public void actionPerformed(ActionEvent e) {
                     System.out.println("Guard arrived");
                 }
             });
            
     
            btn1.setText("Location save");
            btn2.setVisible(true);
            btn2.setText("Send backup");
            
                    
           btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               
            sendGuard("Send Backup");
                
            }
        });  
         
            
        } else if (phase == 2) {
            sendGuard("House is safe");
           
            btn1.setVisible(false);
            btn2.setVisible(false);
           
        }
    }

 

   public static void  sendGuard(String houseStatus) {
     try {
         Socket socket = new Socket("localhost", 4321);
         DataOutputStream toServer = new DataOutputStream(socket.getOutputStream()); 
         toServer.writeUTF("Send Backup");
         System.out.println("backup was sent");
     
     } catch (IOException ex) {
         Logger.getLogger(RutumhuGuard.class.getName()).log(Level.SEVERE, null, ex);
     }
       
   
  }
   
    public static void main(String[] args) {
	
        RutumhuGuard myThis = new RutumhuGuard();
       
        Socket socket;  
        String action;
        String addressToGoTo;
      try {
          socket = new Socket("localhost", 4321);
          
          DataOutputStream toServer = new DataOutputStream(socket.getOutputStream()); 
          toServer.writeUTF("Guard");
           
          DataInputStream fromServer = new DataInputStream(socket.getInputStream()); 
     
         if(address.equals("No alarms")){
          
          btn1.setVisible(false);
           btn2.setVisible(false);
           toServer.writeUTF("No action");
          
      } else{
             
             nextPhase();
         
         }
    
          
          
      } catch (IOException ex) {
          Logger.getLogger(RutumhuGuard.class.getName()).log(Level.SEVERE, null, ex);
      }
        
        
	}
}

                 

