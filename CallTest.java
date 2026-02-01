class CallTest
{
void change(int i)
{
i=i+1;
System.out.println("Inside function i="+i);
}
}
class CallByValue{
public static void main(String args[])
{
CallTest ob=new CallTest();
int a=10;
System.out.println("Before call a="+a);
ob.change(a);
System.out.println("After call a="+a);
}}
