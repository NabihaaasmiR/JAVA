class Box
{
double width;
double height;
double depth;
void volume()
{
System.out.println("Volume is:");
System.out.println(width*height*depth);
}}
class BoxDemo3
{
public static void main(String args[])
{
Box b1,b2;
b1=new Box();
b1.width=10;b1.height=5;b1.depth=8;
b1.volume();
b2=new Box();
b2.width=5;b2.height=15;b2.depth=4;
b2.volume();
}}