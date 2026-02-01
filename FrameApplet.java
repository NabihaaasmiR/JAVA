import java.applet.*;
import java.awt.*;
import java.awt.event.*;
class Frame2 extends Frame{
Frame2(String title){
super(title);
addWindowListener(new WindowAdapter(){
public void windowClosing(WindowEvent we){
dispose();
}
});
}}
public class FrameApplet extends Applet implements ActionListener{
public void init(){
Button b=new Button("Create Frame");
b.addActionListener(this);
add(b);
}
public void actionPerformed(ActionEvent ae){
Frame2 f2=new Frame2("My new Window");
f2.show();
f2.setSize(300,300);
}}