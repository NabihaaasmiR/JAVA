class RefTest
{
int a,b;
void change(RefTest o)
{
o.a+=2;
o.b-=2;
}
void show()
{
System.out.println("A="+a+",B="+b);
}}
class CallByRef
{
public static void main(String args[])
{
RefTest ob1=new RefTest();
RefTest ob2=new RefTest();
ob2.a=10;
ob2.b=20;
System.out.println("Before calling change");
ob2.show();
ob1.change(ob2);
System.out.println("After calling change");
ob2.show();
}}