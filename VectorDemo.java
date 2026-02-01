import java.util.*;
class VectorDemo
{
public static void main(String args[])
{
Vector list=new Vector();
for(int i=0;i<args.length;i++)
{
list.addElement(args[i]);
}
list.insertElementAt("JAVA",2);
list.removeElementAt(5);
int size=list.size();
String l[]=new String[size];
list.copyInto(l);
System.out.println("List of Language");
for(int i=0;i<size;i++)
{
System.out.println(l[i]);
}}}