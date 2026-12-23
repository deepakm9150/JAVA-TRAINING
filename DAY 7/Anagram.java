import java.util.HashMap;
class Anagram {
    public static boolean areAnagrams(String s1, String s2) {
        if(s1.length()!=s2.length()){
            return false;
        }
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }
            else{
                map.put(ch,1);
            }
        }
        
        for(int i=0;i<s2.length();i++){
            char ch=s2.charAt(i);
            if(!map.containsKey(ch)){
                return false;
            }
            map.put(ch,map.get(ch)-1);
        }
        
        for(int i: map.values()){
            if(i!=0){
                return false;
            }
        }
        
        
        return true;
    }

    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";
        if(areAnagrams(s1,s2)){
            System.out.println(s1+" and "+s2+" are anagrams.");
        }
        else{
            System.out.println(s1+" and "+s2+" are not anagrams.");
        }
    }
}