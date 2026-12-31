import java.util.HashMap;
class LongestSubarray {
    public int longestSubarray(int[] arr, int k) {

    HashMap<Integer, Integer> map = new HashMap<>();

           int sum = 0;
           int maxLen = 0;

           for (int i = 0; i < arr.length; i++) {

               sum += arr[i];

               if (sum == k) {
                   maxLen = i + 1;
               }

    
               if (map.containsKey(sum - k)) {

                   int len = i - map.get(sum - k);

                   maxLen = Math.max(maxLen, len);
               }


               if (!map.containsKey(sum)) {
                   map.put(sum, i);
               }    
           }
    return maxLen;
}

    public static void main(String[] args) {
        LongestSubarray longestSubarray = new LongestSubarray();
        int[] arr = {1, -1, 5, -2, 3};
        int k = 3;
        int result = longestSubarray.longestSubarray(arr, k);
        System.out.println("Length of the longest subarray: " + result);
    }
}