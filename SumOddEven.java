class SumOddEven
{
public static void main(String args[])
{
int OddSum=0,EvenSum=0;
for(int i=1;i<=100;i++)
{
if(i%2==0)
EvenSum+=i;
else
OddSum+=i;
}
System.out.println("Sum of Odd Bumbers:"+OddSum+"\nSum of Even Numbers:"+EvenSum);
}}