class Student
{ //data member,properties,feature,attributes
    int id;
    String name;
    float cgpa;
    char grade;
    String dept;

    //behaviour
    boolean isAttendingClass(boolean ans)
    {
        return ans;

    }
    void dsplayDetails()
    {
        System.out.println("ID: "+id);
        System.out.println("NAme: "+name);
        System.out.println("Grade: "+grade);
        System.out.println("cgpa: "+cgpa);
        System.out.println("dept: "+dept);
    }
}


class ClassObject

{
    public static void main(String[] args) 
    {
        //syntax
        // className objectNAme=new className();
        Student s1=new Student();
        s1.id=1;
        s1.name="Deepak";
        s1.cgpa=6.7f;
        s1.grade='A';
        s1.dept="AI&Ds";
        System.out.println("Status: "+s1.isAttendingClass(true));
        s1.dsplayDetails();
        System.out.println("--------------------------");
        Student s2=new Student();
        s2.id=2;
        s2.name="Nithisri";
        s2.cgpa=6.7f;
        s2.grade='A';
        s2.dept="AI&Ds";
        System.out.println(""+s2.isAttendingClass(true));
        s2.dsplayDetails();
    }

}