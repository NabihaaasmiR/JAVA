package Math;
public class MathFun
{
public int fact(int num)
{
if(num==1)
return 1;
else 
return(num*fact(--num));
}
public int square(int num)
{
return(num*num);
}
public int cube(int num)
{
return(num*num*num);
}
public int sum(int a,int b)
{
return(a+b);
}
public float sum(float a,float b)
{
return(a+b);
}
public int multiply(int a,int b)
{
return(a*b);
}
public float multiply(float a,float b)
{
return(a*b);
}
}

