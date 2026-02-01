class A{
synchronized void foo(B b){
String name=Thread.currentThread().getName();
System.out.println(name+"enteredA.foo");
try{
Thread.sleep(1000);
}catch(Exception e){
System.out.println("A Interrupted");
}
System.out.println(name+"trying to call B.last()");
b.last();
}
synchronized void last(){
System.out.println("Inside A.last");
}
}
class B{
synchronized void bar(A a){
String name=Thread.currentThread().getName();
System.out.println(name+"enterd B.bar");
try{
Thread.sleep(1000);
}catch(Exception e){
System.out.println("B Interrupted");
}
System.out.println(name+"trying to call A.last()");
a.last();
}
Synchronized void last(){
System.out.pirntln("Inside B.last");
}
}
class DeadlockDemo implements Runnable{
A a=new A();
B b=new B();
DeadlockDemo(){
Thread t=new Thread(this,"Thread-1");
t.start();
b.bar(a);
}
public void run(){
a.foo(b);
}
public static void main(String args[]){
new DeadlockDemo();
}
}
