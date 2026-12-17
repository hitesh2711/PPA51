import java.awt.*;
import java.awt.event.*;

class Gui3
{
    public static void main(String A[])
    {
        Frame fobj = new Frame("Marvellous PPA");
        fobj.setSize(400,400);
        fobj.setVisible(true);
        fobj.addWindowListener(new MarvellousListner());

    }
}
class Marvellouslistner extends WindowAdapter
{
    
    public void  windowClosing(WindowEvent obj)  
    {
        public void windowClosing(WindowEvent obj)
        {
            System.exit(0);
        }
    }
     
}

