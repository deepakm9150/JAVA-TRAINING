public class method_overloading {
    //Different no.of parameters 
    static void add(int a,int b){
            System.out.println("Sum ="+(a+b));
        }


        static void add(int a , int b, int c){
            System.out.println("Sum ="+(a+b+c));
        }
        //Different data types
        void display(int a){
            System.out.println("Integer ="+a);
        }

        void display(float a){
            System.out.println("Float ="+a);
        }
    public static void main(String[] args){
        //method overloding is a mechanism by which
        // we can create more than one func with a same name but different no.of parameters
        // or different type of parameter
       add(1,2);
       add(3, 2, 3);
       method_overloading obj=new method_overloading();
       obj.display(34);
       obj.display(12);
    }
    
}
