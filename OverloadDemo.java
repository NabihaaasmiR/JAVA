 class OverloadDemo
{
void multi()
{
System.out.println("No values to multiply");
}
void multi(int a)
{
System.out.println("a*a:"+a*a);
}
void multi(int a,int b)
{
System.out.println(a+"and"+b+":"+a*b);
}
double multi(double a)
{
return a*a;
}
public static void main(String args[])
{
OverloadDemo ob=new OverloadDemo();
double result;
ob.multi();
ob.multi(10);
ob.multi(10,20);
result=ob.multi(123.25);
System.out.println("Result of ob.multi(123.25):"+result);
}}