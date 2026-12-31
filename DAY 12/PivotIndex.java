class PivotIndex {
    public int pivotIndex(int[] nums) {
        int t=0;
        for(int i=0;i<nums.length;i++){
            t+=nums[i];
        }
        int ls=0;
        for(int i=0;i<nums.length;i++){
            int rs=t-ls-nums[i];

            if(ls==rs){
                return i;
            }
            ls+=nums[i];
        }
        return -1;
    }
    public static void main(String[] args) {
        PivotIndex pivotIndex = new PivotIndex();
        int[] nums = {1, 7, 3, 6, 5, 6};
        int result = pivotIndex.pivotIndex(nums);
        System.out.println("Pivot index: " + result);
    }
}