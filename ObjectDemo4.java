class Student implements Cloneable
{
    public String name;
    public int age;
    public int marks;


public Student(String A,int B,int C)
{
    this.name = A;
    this.age = B;
    this.marks = C;
}
public Object clone() throws CloneNotSupportedException
{
    return super.clone();
}
}

class ObjectDemo4
{
    public static void main(String A[])
    {
        try{
        Student sobj = new Student("sagar",21,89);
        Student sobjX = (Student)sobj.clone();

       // Student sobjX = sobj;//shallow method
         System.out.println("name os:"+sobj.name);
         System.out.println("age os:"+sobj.age);
         System.out.println("marks os:"+sobj.marks);
        
         
         System.out.println("name os:"+sobjX.name);
         System.out.println("age os:"+sobjX.age);
         System.out.println("marks os:"+sobjX.marks);
        }
        catch(Exception obj)
        {

        }
    
        
    }
}