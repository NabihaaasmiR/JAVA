class FloydTriangle
{
public static void main(String args[])
{
int i,j,r;
for(i=0;i<5;i++)
{
r=i%2;
for(j=0;j<=i;j++)
{
r=(r==0)?1:0;
System.out.print(r+"\t");
}
System.out.print("\n");
}}}