import java.io.*;
class WriteBytes
{
public static void main(String args[])
{
byte cities[]={'D','e','l','h','i','\n','C','h','e','n','n','a','i','\n','L','o','n','d','o','n','\n'};
FileOutputStream ofile=null;
try
{
ofile=new FileOutputStream("city.txt");
ofile.write(cities);
ofile.close();
}
catch(IOException ioe)
{
System.out.println(ioe);
System.exit(-1);
}}}