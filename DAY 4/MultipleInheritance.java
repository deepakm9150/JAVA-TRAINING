class Father{
    void Working()
    {
        System.out.println("Father is doing study ....");
    }
}
class Child extends Father{
    @Override
    void Working(){
        
        System.out.println("Child is doing study ....");
    }
}

class MultipleInheritance{
    public static void main(String[] args){
       Father f = new Father();
       f.Working();
        
       Child c = new Child();
        c.Working();
        
    }
}