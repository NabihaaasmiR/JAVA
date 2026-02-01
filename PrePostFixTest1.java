class PrePostFixTest1{
public static void main(String args[]){
int x=10;
System.out.println("Initial value of X:"+x);
System.out.println("X value in println:"+x++);
System.out.println("After post increment X:"+x);
System.out.println("________________________");
x=10;
System.out.println("Initial value of X:"+x);
System.out.println("X value in println:"+ ++x);
System.out.println("After pre increement X:"+x);
}
}