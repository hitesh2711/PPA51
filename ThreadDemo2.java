class Demo extends Thread{
    public void run()
    {
        System.out.println("thread is running");
    }
}

class ThreadDemo2
{
    public static void main(String A[])
    {
        System.out.println("inside main thread");

        Demo dobj = new Demo();
        Thread tobj = new Thread(dobj);

        tobj.start();
    
    }
}