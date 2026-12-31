//Given an array of integers nums and an integer k,
//  return the total number of subarrays whose sum equals to k
import java.util.HashMap;
    class Subarraysum {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        
        int sum = 0;
        int count = 0;
        map.put(0, 1);
        for (int i = 0; i < nums.length; i++) {
             sum += nums[i];
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
    public static void main(String[] args) {
        Subarraysum subarraysum = new Subarraysum();
        int[] nums = {1, 1, 1};
        int k = 2;
        int result = subarraysum.subarraySum(nums, k);
        System.out.println("Total number of subarrays: " + result);
    }
}