class ScopeDemo{
public static void main(String args[]){
int x;
x=10;
{
int y=20;
System.out.println("X="+x+"Y="+y);
}
System.out.println("x is"+x);
}
}