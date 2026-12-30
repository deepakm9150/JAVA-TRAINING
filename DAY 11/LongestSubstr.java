//longest substring with k unique characters

import java.util.HashMap;

class LongestSubstr{

    static int longestKSubstr(String s, int k) {
        // code here
        HashMap<Character,Integer> map=new HashMap<>();
        int l=0;
        int maxlen=Integer.MIN_VALUE;
        
        for(int r=0;r<s.length();r++){
            char ch=s.charAt(r);
            map.put(ch,map.getOrDefault(ch,0)+1);
            
            while(map.size()>k){
                char left=s.charAt(l);
                map.put(left,map.getOrDefault(left,0)-1);
                if(map.get(left)==0){
                    map.remove(left);
                }
                l++;
            }
            if(map.size()==k){
                maxlen=Math.max(maxlen,r-l+1);
            }
        }
        
        return maxlen==Integer.MIN_VALUE ? -1 : maxlen ;
    }

    public static void main(String args[]){
        String s="aabacbebebe";
        int k=3;
        System.out.println("Length of Longest substring :"+ longestKSubstr(s, k));
    }
}