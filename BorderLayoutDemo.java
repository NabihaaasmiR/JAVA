import java.awt.*;
import java.applet.*;
import java.util.*;
public class BorderLayoutDemo extends Applet{
  public void init(){
    setLayout(new BorderLayout());
    add(new Button("This is across the top"),BorderLayout.NORTH);
    add(new Label("This footer message might go here."),BorderLayout.SOUTH);
    add(new Button("Right"),BorderLayout.EAST);
    add(new Button("Left"),BorderLayout.WEST);
    String msg="The reasonable man adapts"+"himself to the world;\n"+"the unreasonable one persists in"+"Therefore all progress depends"+"On the unresonable man.\n\n"+"-George Bernard Shaw\n\n";
    add(new TextArea(msg),BorderLayout.CENTER);
	}
}
