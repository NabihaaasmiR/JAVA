import java.awt.*;
import java.awt.event.*;
class MessageBox extends Dialog{
MessageBox(Frame fm,String lab){
super(fm,"Message",true);
setLayout(new GridLAyout(2,1,0,0));
Panel p1=new Panel();
Panel p2=new Panel();
Button b1,b2;
p1.setFont(new Font("TimesRoman",Font.BOLD,18));
p1.setLayout(new FlowLayout(FlowLayout.CNETER,20,15));
p2.setLayout(new FlowLayout(FlowLayout.CENTER.20,20));
p1.add(new Label(lab));
b1=new Button("OK");
b1.addActionListener(new B1());
p2.add(b1);
b2=new Button("Cancel");
b2.addActionListener(new B1());
p2.add(b2);
add(p1);
add(p2);
setSize(350,125);
setTitle("Message Box");
addWindowListener(new WindowAdapter(){
public void windowClosing(WindowEvent w){
System.exit(0);}
});
}
class B1 implements ActionListener{
public void actionPerformed(ActionEvent e){
try{
Button ok=(Button)e.getSource();
String s=ok.getLabel();
if(s.equals("OK"))))||s.equals("Cancel")){
dispose();
System.exit(0);
}
}catch(Exception n){}
}}}
public class MessageApplication extends Frame{
boolean a;
MessageApplication(){
MEssageBox mb=new MessageBox(this,"Java Alert:This is a Message Box");
mb.setLocation(200,200);
mb.setVisible(true);
a=false;
public static void main(String args[]){
MessageApplication fm=new MessageApplication();
System.out.println ("Popping out message box");
fm.setVisible(true);
}}