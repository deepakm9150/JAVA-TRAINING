import java.util.HashMap;
class MajorityElement {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num, 0) + 1);
        }
        for(int i:nums){
            if(map.get(i)>nums.length/2){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        MajorityElement me = new MajorityElement();
        int[] nums = {3, 2, 3};
        System.out.println(me.majorityElement(nums));
    }
}