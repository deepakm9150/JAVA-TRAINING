//find small window that contains all 0,1,2 at only once
//given string contains only 0,1,2

import java.util.HashMap;

class Smallwindow{
    static int SmallestSubstring(String s){
         HashMap<Character,Integer> map=new HashMap<>();
        int l=0;
        int minlen=Integer.MAX_VALUE;
        
        for(int r=0;r<s.length();r++){
            char ch=s.charAt(r);
            map.put(ch,map.getOrDefault(ch,0)+1);
            
            while(map.size()==3){
                minlen=Math.min(minlen,r-l+1);
                char left=s.charAt(l);
                map.put(left,map.getOrDefault(left,0)-1);
                
                if(map.get(left)==0){
                    map.remove(left);
                }
                l++;
            }
        }
        return minlen==Integer.MAX_VALUE ? -1: minlen;
    }

    public static void main(String args[]){
        String s="10212";
        System.out.println("Minimum length of window :"+SmallestSubstring(s));
    }
}