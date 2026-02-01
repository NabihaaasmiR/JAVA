class Rect{
int length;
int breadth;
static int count;
Rect()
{
count++;
}
static{
count=0;
System.out.println("Inside static block");
}
public static void main(String args[])
{
System.out.println("No of Objects:"+Rect.count);
Rect r1,r2;
r1=new Rect();
System.out.println("No of Objects:"+r1.count);
r2=new Rect();
System.out.println("No of Objects:"+Rect.count);
}}