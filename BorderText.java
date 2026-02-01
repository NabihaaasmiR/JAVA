import java.awt.*;
public class BorderText extends java.appletApplet{
setLayout(new BorderLayout(5,5));
add("South",new Button("Button of the Applet"));
add("North",new Button("Top of the Applet"));
add("East",new Button("Right"));
add("West",new Button("Left"));
add("Center",new TextArea("Appears at the center"));
}
public Insets getInsets(){
return new Insets(20,20,10,10);
}}