class Command
{
    public static void main(String Arg[])
    {
        System.out.println("number of command line argument are:"+Arg.length);

        for(int i = 0;i<Arg.length;i++)
        {
           System.out.println(Arg[i]);
        }
    }
}

//javac Command.java
//java Command hello 21 marvellous