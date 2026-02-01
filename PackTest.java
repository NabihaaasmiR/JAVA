import Math.MathFun;
class PackTest
{
public static void main(String args[])
{
MathFun mf=new MathFun();
System.out.println("Factorial:"+mf.fact(5));
System.out.println("Square:"+mf.square(5));
System.out.println("Cube:"+mf.cube(5));
System.out.println("Sum of Two Integers:"+mf.sum(5,5));
System.out.println("Sum of Two Float Numbers:"+mf.sum(5.5f,5.3f));
}}