import java.io.*;
class RandomAccess
{
public static void main(String args[])
{
RandomAccessFile rfile;
try
{
rfile=new RandomAccessFile("city.txt","rw");
rfile.seek(rfile.length());
rfile.writeBytes("Mumbai\n");
rfile.writeBytes("Chennai\n");
rfile.writeBytes("Coimbatore\n");
rfile.close();
}
catch(IOException io)
{
System.out.println(io);
}}}