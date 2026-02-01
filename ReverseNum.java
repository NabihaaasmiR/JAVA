class ReverseNum
{
public static void main(String args[])
{
int num=12345;
int revnum=0;
System.out.println("Number:"+num);
while(num>0)
{
revnum=revnum*10+num%10;
num/=10;
}
System.out.println("Reversed Number:"+revnum);
}}