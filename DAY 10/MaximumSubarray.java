class MaxmimumSubarray{
    static int maxSubarraySum(int[] arr, int k) {
        int l=0;
        int sum=0;
        int maxsum=0;
        for(int r=0;r<arr.length;r++){
            sum+=arr[r];
            
            if(r-l+1==k){
                maxsum=Math.max(sum,maxsum);
                sum-=arr[l];
                l++;
            }
        }
        return maxsum;
    }

    public static void main(String[] args){
        int arr[]={100,200,300,400};
        int k=2;
        System.out.println("Maximum Sum :"+maxSubarraySum(arr,k));
    }
}