import java.lang.*;
class Manipulate
{
public static void main(String args[])
{
StringBuffer s1=new StringBuffer("Object Language");
System.out.println("\nOriginal String:"+s1);
System.out.println("\nLength of the String:"+s1.length());
for(int i=0;i<s1.length();i++)
{
int p=i+1;
System.out.println("Character at Position"+p+"is:"+s1.charAt(i));
}
String s2=new String(s1.toString());
int pos=s2.indexOf("Language");
System.out.println("Position ofLanguage:"+pos);
s1.insert(pos,"Oriented");
System.out.println("\nModified String:"+s1);
s1.setCharAt(6,'-');
System.out.println("\nString Now:"+s1);
s1.append("improves security");
System.out.println("\nAppend String:"+s1);
}}