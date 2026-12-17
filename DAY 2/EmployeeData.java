class Employee{
    int id;
    String name;
    String address;
    String email;
    String phone;
    String dep;

    boolean is_login(boolean a){
        return a;
    }

    void display(){
        System.out.println("ID : "+id);
        System.out.println("Name :"+name);
        System.out.println("Address :"+address);
        System.out.println("Email :"+email);
        System.out.println("Phone :"+phone);
        System.out.println("Department :"+dep);
      }

}
class EmployeeData{
    public static void main(String[] args){
        Employee e1=new Employee();
        e1.id=101;
        e1.name="Deepak";
        e1.address="Erode";
        e1.email="mdeepak67109@gmail.com";
        e1.phone="8056410247";
        e1.dep="IT";
        System.out.println("Login :"+ e1.is_login(true));
        e1.display();
        System.out.println("-----------------");
    }
}
