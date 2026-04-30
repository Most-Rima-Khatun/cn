import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client{
    public static void main(String []args) throws Exception{
        Socket s = new Socket("localhost",7777);
        DataOutputStream dsOut = new DataOutputStream(s.getOutputStream());
        DataInputStream dsIn = new DataInputStream(s.getInputStream());

        //dsOut.writeUTF("How are you ....?");
        Scanner sc = new Scanner(System.in);
        String command = "";

        while(!command.equalsIgnoreCase("EXIT")){
            System.out.println("Enter Command(TIME/DATE/MSG<text>/EXIT):");
            command = sc.nextLine();

            dsOut.writeUTF(command);

            String res = dsIn.readUTF();
            System.out.println("SERVER :" + res);
        }
        dsOut.close();
        dsIn.close();
        sc.close();
        s.close();
    }
}
