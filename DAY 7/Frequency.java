import java.util.HashMap;
class Frequency {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int max = 0;
        for (int freq : map.values()) {
            max = Math.max(max, freq);
        }
       int count = 0;
        for (int freq : map.values()) {
            if (freq == max) {
                count += freq;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Frequency freq = new Frequency();
        int[] nums = {1, 2, 2, 3, 3, 3};
        System.out.println(freq.maxFrequencyElements(nums));
    }
}