import java.applet.*;
import java.awt.*;
import java.awt.event.*;
public class MouseAdapterDemo extends Applet{
public void init(){
setBackground(Color.black);
addMouseListener(new MyMouseAdapter(this));
}}
class MyMouseAdapter extends MouseAdapter{
MouseAdapterDemo m;
public MyMouseAdapter(MouseAdapterDemo m){
this.m=m;
}
public void mousePressed(MouseEvent me){
m.setBackground(Color.red);
m.repaint();
}
public void mouseReleased(MouseEvent me){
m.setBackground(Color.green);
m.repaint();
}}