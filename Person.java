class Person{
String name;
int age;
Person()
{
name="Unknown";
age=0;
}
Person(String n,int a)
{
name=n;
age=a;
}
void show()
{
System.out.println("Name:"+name+",Age:"+age);
}
public static void main(String args[]){
Person p;
p=new Person();
p.show();
p=new Person("Babu",35);
p.show();
}}