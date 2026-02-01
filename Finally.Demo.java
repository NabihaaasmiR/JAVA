class FinallyDemo
{
static void procA()
{
try{
System.out.println("inside procA");
throw nes RuntimeException("demo");
}
finally
{
System.out.println("procA's finally");
}}
static void procB()
{
try{
System.out.println("inside procC");
}
finally
{
Syatem.out.println("procC's finally");
}}
public static void main(String args[])
{
try{
procA();
}
catch(Exception e)
{
System.out.println("Exception caught");
}
procB();
procC();
}}