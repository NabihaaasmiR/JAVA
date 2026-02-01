import java.net.*;
import java.io.*;
public class EchoClient{
static final int serverPort=1026;
static final int packetSize=1024;
public static void main(String args[])throws
UnknownHostException,SocketException{
DatagramSocket socket;
DatagramPacket packet;
InetAddress address;
String messageSend;
String messageReturn;
byte[] data;
if(args.length!=2)
{
System.out.println("Usage Error:Java EchoClient <Server name> <Message>");
System.exit(0);
}
address=InetAddress.getByName(args[0]);
socket=new DatagramSocket();
data=new byte[packetSize];
messageSend=new String(args[1]);
messageSend.getBytes(0,messageSend.lenght(),data,0);
packet=new DatagramPacket(data,data.length,address,serverPort);
System.out.println("Trying to send packet");
try{
socket.send(packet);
}
catch(IOException ie){
System.out.println("Could not Send:"+ie.getMessage());
System.exit(0);
}
packet=new DatagramPacket(data,data.length);
try{
socket.receive(packet);
}
catch(IOException iee){
System.out.pritnln("Could not receive:"+iee.getMessage());
System.exit(0);
}
messageReturn=new String(packet.getData(),0);
System.out.println("Message Returned:"+messageReturn.trim());
}
}