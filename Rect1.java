class Rect1{
int length;
int breadth;
static int count;
Rect1()
{
count++;
}
static{
count=0;
System.out.println("Inside static block");
}
static void displayCount()
{
System.out.println("No of Object:"+count);
}
public static void main(String args[])
{
Rect1 r1,r2;
Rect1.displayCount();
r1=new Rect1();
r1.displayCount();
r2=new Rect1();
Rect1.displayCount();
}}