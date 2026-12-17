class Student 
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
public String toString()
{
    System.err.println("inside our toString method");
    return name+" "+age+" "+marks;
}
}

class ObjectDemo5
{
    public static void main(String A[])
    {
        Student sobj = new Student("sagar", 021, 89);
        System.out.println(sobj);
        
    }
}