import java.lang.*;
import java.io.*;
class book
{
int bno;
String bname;
double price;
public book(int n,String bn,double p)
{
bno=n;
bname=bn;
price=p;
}
void display()
{
System.out.println("\nBook Number="+bno);
System.out.println("\nBook Name="+bname);
System.out.println("\nBook Price="+price);
}}
class purchase extends book
{
int qord;
double netcost;
public purchase(int n1,String bn1,double p1,int q)
{
super(n1,bn1,p1);
qord=q;
}
void display()
{
netcost=qord*super.price;
super.display();
System.out.println("\nQuantity ordered"+qord);
System.out.println("\nNet cost="+netcost);
}}
class Inherit1
{
public static void main(String args[])
{
purchase pur=new purchase(10,"Black Bookof Java",500.00,34);
pur.display();
}}
