class ArrayDemo
{int i;
int arr[]={1,2,3,4,5,6,7,8,9,10};
void result()
{
System.out.println("Array details\n");
for(i=0;i<10;i++)
{
System.out.print(arr[i]+"\t");
}
}
public static void main(String args[])
{ArrayDemo d=new ArrayDemo();
d.result();
}}