class Point{
int x,y;
Point(int x,int y)
{
this.x=x;
this.y=y;
}
void display()
{
System.out.println("x="+x+"y="+y);
}
public static void main(String args[])
{Point pp=new Point(10,20);
pp.display();
}}