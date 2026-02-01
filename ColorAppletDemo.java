import java.awt.*;
import java.applet.*;
public class ColorAppletDemo extends Applet{
public void paint(Graphics g){
Font f=new Font("TimesRoman",Font.BOLD,20);
Font f1=new Font("Courier",Font.ITALIC,20);
Font f2=new Font("Helvitica",Font.PLAIN,20);
g.setColor(Color.red);
g.setFont(f);
g.drawString("Be Happy.Be hopeful",30,30);
g.setColor(Color.blue);
g.setFont(f1);
g.drawString("Be happy,Be hopeful",30,70);
g.setColor(Color.pink);
g.setFont(f2);
g.drawString("Be happy.Be hopeful",30,110);
}}
