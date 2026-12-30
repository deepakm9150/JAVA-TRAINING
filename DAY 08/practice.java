class practice {
    // print starting and ending index of maximum subarray
    // and print Subarray

    // static int maxSubArray(int[] nums){
    //     int maxSum = nums[0];
    //     int currSum=nums[0];

    //     for(int i=0;i<nums.length;i++){
            
    //         currSum=Math.max(nums[i],currSum+nums[i]);

    //         maxSum=Math.max(currSum,maxSum);
            
    //     }
    //     return maxSum;

    // }

    static int maxSubArrayWithIndex(int[] nums){
        int maxSum = nums[0];
        int currSum=nums[0];
        int start=0;
        int end=0;
        int s=0;

        for(int i=1;i<nums.length;i++){
            
            if(nums[i]>currSum+nums[i]){
                currSum=nums[i];
                s=i;
            }else{
                currSum+=nums[i];
            }

            if(currSum>maxSum){
                maxSum=currSum;
                start=s;
                end=i;
            }
            
        }
        System.out.println("Starting index: "+start);
        System.out.println("Ending index: "+end);
        System.out.print("Subarray: ");
        for(int i=start;i<=end;i++){
            System.out.print(nums[i]+" ");
        }
        System.out.println();
        return maxSum;

    }


    public static void main(String[] nums) {
        
        int arr[]={-2,1,-3,4,-1,2,1,-5,4};
        // System.out.println(maxSubArray(arr));
        System.out.println(maxSubArrayWithIndex(arr));
        
    }
}