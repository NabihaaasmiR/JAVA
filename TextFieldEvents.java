import java.applet.*;
import java.awt.*;
import java.awt.event.*;
public class TextFieldEvents extends Applet implements ActionListener,TextListener{
TextArea ta;
TextField tf;
public void init(){
tf=new TextField(20);
tf.addActionListener(this);
tf.addTextListener(this);
add(tf);
ta=new TextArea(10,20);
add(ta);
}
public void actionPerformed(ActionEvent ae)
{
ta.append("ActionEvent:"+ae.getActionCommand()+"\n");
}
public void textValueChanged(TextEvent te)
{
ta.setText("TextEvent:"+tf.getText()+"\n");
}}