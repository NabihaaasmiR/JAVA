import java.io.*;
class DataStream{
public static void main(String args[])
{
DataInputStream dis=null;
DataOutputStream dos=null;
File intfile=new File("rand.dat");
try
{
dos=new DataOutputStream(new FileOutputStream(intfile));
for(int i=0;i<20;i++)
dos.writeInt((int)(Math.random()*100));
}
catch(IOException ioe)
{
System.out.println(ioe.getMessage());
}
finally
{
try
{
dos.close();
}
catch(IOException ioe){}
}
try
{
dis=new DataInputStream(new FileInputStream(intfile));
for(int i=0;i<20;i++)
{
int n=dis.readInt();
System.out.println(n+"");
}}
catch(IOException ioe)
{
System.out.println(ioe.getMessage());
}
finally
{
try{
dis.close();
}
catch(IOException ioe){}
}}}