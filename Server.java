import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalTime;
import java.time.LocalDate;

class Server{
    public static void main(String []args) throws Exception{

        ServerSocket ss = new ServerSocket(7777);
        System.out.println("Server started waiting ....for client");
        Socket s1 = ss.accept();

        System.out.println("Client Connected");

        DataInputStream dsIn = new DataInputStream(s1.getInputStream());
        DataOutputStream dsOut = new DataOutputStream(s1.getOutputStream());

        while(true){
            String input = dsIn.readUTF();
            String response  = "";
            //command & optional data

            String[] parts = input.split(" ",2);
            String command = parts[0].toUpperCase();
            switch(command){
                case "TIME": 
                    response = LocalTime.now().toString();
                    break;
                case "DATE":
                    response = LocalDate.now().toString();
                    break;
                case "MSG":
                    if(parts.length > 1){
                        response = parts[1]; // echo message
                    }else{
                        response = "No message provided";
                    }
                    break;
                case "EXIT ":
                    response  = "Connection Closed";
                    dsOut.writeUTF(response);
                    dsIn.close();
                    dsOut.close();
                    s1.close();
                    ss.close();
                    return;
                default:
                    response = "Invalid command";
                    break;
            }
            
            System.out.println("Client:" + input);
            System.out.println("Response:"+ response);
            dsOut.writeUTF(response);
        }

        // String msg = (String) dsIn.readUTF();
        // System.out.println("Messege......" + msg);
        // s1.close();

    }
}