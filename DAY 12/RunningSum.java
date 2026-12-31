class RunningSum {
    public int[] runningSum(int[] nums) {
      int p[]=new int[nums.length];
        p[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            p[i]=p[i-1]+nums[i];
        }
        return p;

     }
     public static void main(String[] args) {
        RunningSum runningSum = new RunningSum();
        int[] nums = {1, 2, 3, 4};
        int[] result = runningSum.runningSum(nums);
        System.out.print("Running sum: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}