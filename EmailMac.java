import java.io.*;
import javax.net.ssl.*;
import java.util.*;
import java.net.*;

class Email {

  private static DataOutputStream dos;
  public static BufferedReader br;

  public static void main(String argv[]) throws Exception {
    // String user = "jarintasnim233@gmail.com";
    // String pass = "nhngijsrcbdlxycd";
    String user = "s2112376130@ru.ac.bd";
    String pass = "fwjpfyqskfxsqsgn";

    String username = new String(Base64.getEncoder().encode(user.getBytes()));
    String password = new String(Base64.getEncoder().encode(pass.getBytes()));
    SSLSocket s = (SSLSocket) SSLSocketFactory.getDefault().createSocket("smtp.gmail.com", 465);
    dos = new DataOutputStream(s.getOutputStream());
    br = new BufferedReader(new InputStreamReader(s.getInputStream()));

    System.out.println("SERVER: " + br.readLine());

    send("EHLO smtp.gmail.com\r\n");
    String line;
    while ((line = br.readLine()) != null) {
      System.out.println("SERVER: " + line);
      if (line.startsWith("250 "))
        break; 
    }

    send("AUTH LOGIN\r\n");
    System.out.println("SERVER: " + br.readLine());

    send(username + "\r\n");
    System.out.println("SERVER: " + br.readLine());

    send(password + "\r\n");
    System.out.println("SERVER: " + br.readLine());

    send("MAIL FROM:<s2112376130@ru.ac.bd>\r\n");
    System.out.println("SERVER: " + br.readLine());

    send("RCPT TO:<rimacse29.ru@gmail.com>\r\n");
    System.out.println("SERVER: " + br.readLine());

    send("DATA\r\n");
    System.out.println("SERVER: " + br.readLine());

    send("FROM: s211237630@ru.ac.bd\r\n");
    send("TO: rimacse29.ru@gmail.com\r\n");
    send("Subject: Email Test" + "\r\n");
    send("\r\n");

    String mac = getMacAddress();
    send("This is a Test Email. Thank You.\r\n");
    send("MAC Address: " + mac + "\r\n");
    send(".\r\n");

    System.out.println("SERVER: " + br.readLine());

    send("QUIT\r\n");
    System.out.println("SERVER: " + br.readLine());

  }
  public static String getMacAddress() throws Exception{
    InetAddress ip = InetAddress.getLocalHost();
    NetworkInterface network = NetworkInterface.getByInetAddress(ip);

    byte[] mac = network.getHardwareAddress();
    StringBuilder sb = new StringBuilder();
    for(int i = 0; i < mac.length;i++){
      sb.append(String.format("%02X%s",mac[i],(i<mac.length - 1) ? "-":""));
    }
    return sb.toString();
  }

  private static void send(String s) throws Exception {
    dos.writeBytes(s);
    dos.flush();
    Thread.sleep(500);
    System.out.println("CLIENT: " + s);
  }
}