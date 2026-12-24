public class MaximumSubarray {
    //Return the sum of the subarray whose sum is maximum of all
    static int maxsum(int nums[]){
        int max=nums[0];
        for(int i=0;i<nums.length;i++){
            int sum=0;
            for(int j=i;j<nums.length;j++){
                sum+=nums[j];
                if(sum>max){
                    max=sum;
                }
            }
        }
        return max;
    }

    //kadens algorithm
    //print starting and ending index of maximum sum subarry 
    //print subarray
    static int maxKadens(int nums[]){
        int s=nums[0];
        int maxsum=nums[0];
        for(int i=1;i<nums.length;i++){
            s=Math.max(nums[i],s+nums[i]);
            maxsum=Math.max(s,maxsum);
        }
        return maxsum;
    }


    public static void main(String args[]){
        int nums[]={-2,1,-3,4,-1,2,1,-5,4};
        System.out.println("Maximum sum of subarray: "+maxsum(nums));
        System.out.println("Maximum sum of subarray(using kadanes algorithm): "+maxKadens(nums));
    }
}
