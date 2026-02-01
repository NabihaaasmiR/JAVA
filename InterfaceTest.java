interface Area
{
final static double pi=3.14;
double compute(double x,double y);
}
class Rect implements Area
{
public double compute(double x,double y)
{
return(x*y);
}}
class Circle implements Area
{
public double compute(double x,double y)
{
return(pi*x*x);
}}
class InterfaceTest
{
public static void main(String args[])
{
Rect r=new Rect();
Circle c=new Circle();
Area area;
area=r;
System.out.println("Area of the Rectangle="+area.compute(10,20));
area=c;
System.out.println("Area of the circle="+area.compute(10,0));
}
}