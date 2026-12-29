class Maximumvowels {

    static int maxVowels(String s, int k) {

        int l = 0;
        int count = 0;
        int maxCount = 0;

        
        for (int i = 0; i < k; i++) {
            char ch = s.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                count++;
            }
        }

        maxCount = count;

    
        for (int r = k; r < s.length(); r++) {
            char leftChar = s.charAt(l);
            if (leftChar == 'a' || leftChar == 'e' ||
                leftChar == 'i' || leftChar == 'o' ||
                leftChar == 'u') {
                count--;
            }

            l++;

            
            char rightChar = s.charAt(r);

            if (rightChar == 'a' || rightChar == 'e' ||
                rightChar == 'i' || rightChar == 'o' ||
                rightChar == 'u') {

                count++;
            }

            maxCount = Math.max(maxCount, count);
        }

        return maxCount;
    }

    public static void main(String[] args){
        String s="ahdbeijdou";
        int k=3;
        System.out.println("Maximum No.of vowels in window : "+maxVowels(s,k));
    }
}