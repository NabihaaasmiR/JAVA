import java.awt.*;
import java.awt.event.*;
import java.applet.*;
public class ChoiceDemo extends Applet implements ItemListener{
Choice os,browser;
String msg=" ";
public void init(){
os=new Choice();
browser=new Choice();
os.add("Windows 2000");
os.add("Windows ME");
os.add("Linux");
os.add("Unix");
browser.add("Netscape 1.1");
browser.add("Netscape 2.x");
browser.add("Netscape 3.x");
os.add("MacOS");
browser.add("Internet Explorer 2.0");
browser.add("Internet Explorer 3.0");
browser.add("Interner Explorer 4.0");
browser.select("Netscape 4.x");
add(os);
add(browser);
os.addItemListener(this);
browser.addItemListener(this);
}
public void itemStateChanged(ItemEvent ie){
repaint();}
public void paint(Graphics g){
msg="Current OS:";
msg+=os.getSelectedItem();
g.drawString(msg,6,120);
msg="Current Browser:";
msg+=browser.getSelectedItem();
g.drawString(msg,6,140);
}}