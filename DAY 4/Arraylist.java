import java.util.ArrayList;

class Arraylist{
    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(1,80);
        arr.add(50);
        System.out.println(arr.getFirst());
        System.out.println(arr.getLast());
        System.out.println(arr.getClass());
        System.out.println(arr.contains(40));
        System.out.println("Original Arraylist: "+arr);
        System.out.println("Cloned Array list: "+arr.clone());
        arr.remove(2);
        System.out.println("After Removing:"+arr);
        System.out.println(arr.size());

        //for each loop used to iterate containers
        //syntax:  for(Datatype veriable : collection){Statements}
        for(int num: arr){
            System.out.print(num+" ");
        }
    }
}