import java.util.HashMap;
//import java.util.HashSet;
class Hashing{
    public static void main(String[] args)
    {
        // hash set:  it store unique elements only
        // even if we try to add duplicate elements, it will not be added to the hash set

        // {1,2,3,4}
        // 3={1,2,3,4}
        // HashSet<Integer> set = new HashSet<>();
        // set.add(10);
        // set.add(20);
        // set.add(30);
        // set.add(40);
        // set.add(35);
        // System.out.println(set); // Output: [1, 2, 3, 4]
        // set.add(10);
        // System.out.println(set); // duplicate element, will not be added

        // set.remove(10);
        // System.out.println(set.contains(50));
        // System.out.println(set.size());
        // System.out.println(set.isEmpty());
        // set.clear();

        HashMap<Integer,String>map= new HashMap<> ();
        map.put(1, "Aman");
        map.put(2, "Aman");
        map.put(3, "abc");
        map.put(4, "xyz");
        // map.put(1, "Aman");
        System.out.println(map);
        System.out.println(map.containsKey(3));
        System.out.println(map.containsKey(10));

        System.out.println(map.containsValue("Aman"));
        System.out.println(map.containsValue("ritik"));
        

         
    }
}