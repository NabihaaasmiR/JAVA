class Box
{
double width,height,depth;
Box(double w,double h,double d)
{
width=w;
height=h;
depth=d;
}
Box()
{
width=-1;
height=-1;
depth=-1;
}
Box(double len)
{
this(len,len,len);
}
void volume()
{
System.out.println("Volume:"+width*height*depth);
}
}
class ConsOverload{
public static void main(String args[])
{
Box mybox1=new Box(10,20,15);
Box mybox2=new Box();
Box mycube=new Box(7);
mybox1.volume();
mybox2.volume();
mycube.volume();
}}