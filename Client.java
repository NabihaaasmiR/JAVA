import java.lang.*;
import java.io.*;
import java.net.*;
import java.net.InetAddress;
class Client{
public static void main(String ags[]){
Socket sock=null;
DataInputStream dis=null;
DataOutputStream dos=null;
System.out.println("Trying to connect");
try{
InetAddress ip=InetAddress.getByName("localhost");
sock=new Socket(ip,Server.PORT);
dos=new DataOutputStream(sock.getOutputStream());
dos.writeUTF("Hi from client");
DataInputStream is=new DataInputStream(sock.getInputStream());
String serverMsg=new String(is.readUTF());
System.out.println(serverMsg);
}
catch(SocketException e)
{
System.out.println("SocketException"+e);
}
catch(IOException e){
System.out.println("IOException"+e);
}
finally{
try{
sock.close();
}
catch(IOException ie){
System.out.println("Close Error:"+ie.getMessage());
}
}
}
}
