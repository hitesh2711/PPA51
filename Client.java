import java.net.*;
import java.io.*;

class Client
{
    public static void main(String Arg[]) throws Exception
    {
        System.out.println("client application is running...");

    
    
    
        Socket sobj = new Socket("localhost",2100); //request to server
        System.out.println("connection established with the server..");

        PrintStream ps = new PrintStream(sobj.getOutputStream());
        BufferedReader br1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));
        BufferedReader br2 = new BufferedReader(new InputStreamReader(System.in));
        String str1,str2;
        System.out.println("marvellous chat messanger application started...");
        while(!(str1 = br2.readLine()).equals("end"))
        {
            ps.println(str1);
            str2 = br1.readLine();
            System.out.println("enter the message for server:");
            System.out.println("server says :"+str2);
        }
        System.out.println("thankyou for using the marvellous chat application..");

    } 
}