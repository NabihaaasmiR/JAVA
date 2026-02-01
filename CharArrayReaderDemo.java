import java.io.*;
public class CharArrayReaderDemo
{
public static void main(String args[]) throws IOException
{
String temp="abcdefghijklmnopqrstuvwxyz";
int length=temp.length();
char c[]=new char[length];
temp.getChars(0,length,c,0);
CharArrayReader input1=new CharArrayReader(c);
CharArrayReader input2=new CharArrayReader(c,0,5);
int I;
System.out.println("input1 is:");
while((I=input1.read())!=-1)
{
System.out.println((char)i);
}
System.out.println();
System.out.println("input2 is:");
while((I=input2.read())!=-1)
{
System.out.println((char)i);
}
System.out.println();
}}