import java.awt.*;
import java.awt.event.*;
import java.applet.*;
public class CBGroup extends Applet implements
ItemListener{
String msg=" ";
Checkbox Win98,linux,unix,WindowsMe;
CheckboxGroup cbg,cbg1;
public void init(){
cbg=new CheckboxGroup();
cbg1=new CheckboxGroup();
Win98=new Checkbox("Windows 98",cbg,true);
linux=new Checkbox("Linux",cbg,false);
unix=new Checkbox("Unix",cbg1,true);
WindowsMe=new Checkbox("Windows ME",cbg1,false);
add(Win98);
add(linux);
add(unix);
add(WindowsMe);
Win98.addItemListener(this);
linux.addItemListener(this);
unix.addItemListener(this);
WindowsMe.addItemListener(this);}
public void itemStateChanged(ItemEvent ie){
repaint();}
public void paint(Graphics g){
msg="Selection1:";
msg+=cbg.getSelectedCheckbox().getLabel();
g.drawString(msg,6,100);
msg="Selection2:";
msg+=cbg1.getSelectedCheckbox().getLabel();
g.drawString(msg,6,120);
}}