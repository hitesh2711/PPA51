import java.awt.*;
import java.awt.event.*;

class Gui2
{
    public static void main(String A[])
    {
        Frame fobj = new Frame("Marvellous PPA");
        fobj.setSize(400,400);
        fobj.setVisible(true);
        fobj.addWindowListener(new MarvellousListner());

    }
}
class MarvellousListner implements WindowListener
{
    
    public void  windowDeactivated(WindowEvent obj)
    {}
    public void  windowActivated(WindowEvent obj) 
    {}
  
    public void  windowDeiconified(WindowEvent obj)
    {}
    public void windowIconified(WindowEvent obj )
    {}
    public void windowClosed(WindowEvent obj) 
    {}
    public void  windowClosing(WindowEvent obj)  
    {}
    public void  windowOpened(WindowEvent obj )  
    {}
    
   

   
   
        
}

