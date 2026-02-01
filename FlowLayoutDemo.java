 import java.applet.*;
import java.awt.*;
public class FlowLayoutDemo extends Applet{
public void init(){
setLayout(new FlowLayout(FlowLayout.CENTER,5,5));
for(int i=1;i<=10;i++)
{
add(new Button("BUTTON"+i));
}}}