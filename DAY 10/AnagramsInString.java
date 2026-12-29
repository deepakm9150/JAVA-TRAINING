import java.util.*;

class AnagramsInString {
    public List<Integer> findAnagrams(String s, String p) {

        HashMap<Character, Integer> pMap = new HashMap<>();
        HashMap<Character, Integer> sMap = new HashMap<>();

        List<Integer> result = new ArrayList<>();
        int k = p.length();
        int l = 0;
        for (int i = 0; i < k; i++) {
            char ch = p.charAt(i);
            pMap.put(ch, pMap.getOrDefault(ch, 0) + 1);
        }

        for (int r = 0; r < s.length(); r++) {      
            char ch = s.charAt(r);
            sMap.put(ch, sMap.getOrDefault(ch, 0) + 1);
            if (r - l + 1 == k) {
                if (sMap.equals(pMap)) {
                    result.add(l);
                }
                char leftChar = s.charAt(l);
                if (sMap.get(leftChar) == 1) {
                    sMap.remove(leftChar);
                } else {
                    sMap.put(leftChar, sMap.get(leftChar) - 1);
                }
                l++;
            }
        }
        return result;
    }

    public static void main(String args[]) {
        AnagramsInString obj = new AnagramsInString();
        String s = "cbaebabacd";
        String p = "abc";
        List<Integer> result = obj.findAnagrams(s, p);
        System.out.println(result);
    }
}