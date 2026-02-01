import java.io.*;
class SwitchDemo
{
public static void main(String args[])
{
int val1,val2;
char opr;
val1=Integer.parseInt(args[0]);
val2=Integer.parseInt(args[1]);
opr=args[2].charAt(0);
switch(opr)
{
case '+':
System.out.println("Sum="+(val1+val2));
break;
case '-':
System.out.println("Difference="+(val1-val2));
case '*':
System.out.println("Product="+(val1*val2));
case'/':
System.out.println("Quotient="+(val1/val2));
default:
System.out.println("Invalid choice");
}
}
}