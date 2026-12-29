class Maximumavg {
    static double findMaxAverage(int[] nums, int k) {
        int l=0;
        int sum=0;
        int maxsum=Integer.MIN_VALUE;
        for(int r=0;r<nums.length;r++){
            sum+=nums[r];
            if(r-l+1==k){
                maxsum=Math.max(sum,maxsum);
                sum-=nums[l];
                l++;
            }
        }
        return (double)maxsum/k;
    }
 
    public static void main(String[] args){
        int arr[]={1,2,3,4,5,6,7};
        int k=3;
        System.out.println("Maximum avg of size k:"+findMaxAverage(arr, k));
    }
}