import java.applet.*;
import java.awt.*;
import java.awt.event.*;
public class ListEvents extends Applet implements ActionListener,ItemListener
{
TextArea ta;
public void init(){
List l=new List();
l.add("Monitor");
l.add("Keyboard");
l.add("Mouse");
l.add("Light Pen");
l.add("Joy stick");
l.add("Printer");
l.add("Scanner");
l.addActionListener(this);
l.addItemListener(this);
add(l);
ta=new TextArea(10,20);
add(ta);
}
public void actionPerformed(ActionEvent ae)
{ta.append("ActionEvent:"+ae.getActionCommand()+"\n");
}
public void itemStateChanged(ItemEvent ie)
{
List l=(List)ie.getItemSelectable();
ta.append("Item Event"+l.getSelectedItem()+"\n");
}}