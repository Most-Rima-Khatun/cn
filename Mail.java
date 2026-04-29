import java.io.*;
import javax.net.ssl.*;
import java.util.*;
import java.lang.*;

public class Mail {
    private static DataOutputStream dos;
    private static BufferedReader br;

    public static void main(String argv[]) throws Exception{
        String user = "s2112376130@ru.ac.bd";
        String pass = "fwjpfyqskfxsqsgn"; // fwjp fyqs kfxs qsgn

        String username = new String(Base64.getEncoder().encode(user.getBytes()));
        String password = new String(Base64.getEncoder().encode(pass.getBytes()));
        SSLSocket s = (SSLSocket) SSLSocketFactory.getDefault().createSocket("smtp.gmail.com",465);
        
        dos = new DataOutputStream(s.getOutputStream());
        br = new BufferedReader(new InputStreamReader(s.getInputStream()));

        System.out.println("SERVER : " + br.readLine());
        send("EHLO stmp.gmail.com\r\n");
        String line;

        while((line = br.readLine())!= null){
            System.out.println("SERVER : " + line);
            if(line.startsWith("250 ")){
                break;
            }
        }

        send("AUTH LOGIN\r\n");
        System.out.println("SERVER: " + br.readLine());

        send(username + "\r\n");
        System.out.println("SERVER: " );

        send(password + "\r\n");
        System.out.println("SERVER : " + br.readLine());

        send("MAIL FROM:<s21123761330@ru.ac.bd>\r\n");
        System.out.println("SERVER: " + br.readLine());

        send("RCPT TO:<rimacse30.ru@gmail.com>\r\n");
        System.out.println("SERVER: " + br.readLine()); //sender

        send("RCPT TO:<rimacse29.ru@gmail.com>\r\n");
        System.out.println("SERVER: " + br.readLine());//bcc

        send("RCPT TO:<mostcoder30@gmail.com>\r\n");
        System.out.println("SERVER: " + br.readLine());

        send("RCPT TO:<rima3030.bdset@gmail.com>\r\n");
        System.out.println("Server: " + br.readLine()); //cc

        send("RCPT TO:<rimakhatun282@gmail.com>\r\n"); //cc
        System.out.println("SERVER: " + br.readLine());

        send("DATA\r\n");
        System.out.println("SERVER: " + br.readLine());

        send("FROM: s2112376130@ru.ac.bd\r\n");
        send("TO: rimacse30.ru@gmail.com\r\n");
        send("Cc: rima3030.bdset@gmail.com,rimakhatun282@gmail.com\r\n");
        send("Subject:  Test Email" + "\r\n");
        send("\r\n");
        send("This is the test email, Thank you....\r\n");
        send(".\r\n");
        System.out.println("SERVER: " + br.readLine());

        send("QUIT\r\n");
        System.out.println("SERVER: " + br.readLine());

    }
    private static void send(String s) throws Exception{
        dos.writeBytes(s);
        Thread.sleep(1000);
        System.out.print("C: " + s);
    }
}
