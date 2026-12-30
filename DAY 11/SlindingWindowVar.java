
//Variable size window 
//left pointer to remove or shrink 
//right pointer to expand or add elements

//find small subarray with sum=7

public class SlindingWindowVar {
    static int MinSubarray(int arr[],int target){
        int l=0;
        int sum=0;
        int minlen=Integer.MAX_VALUE;

        for(int r=0;r<arr.length;r++){
            sum+=arr[r];

            while(sum>=target){
                if(sum==target){
                    minlen=Math.min(minlen,r-l+1);
                }
                sum-=arr[l];
                l++;
            }
        } 
        return minlen==Integer.MAX_VALUE ? 0:minlen;
    }
     public static void main(String[] args){
        int arr[]={2,3,1,2,4,3};
        int k=7;
        System.out.println("Mimum sbuarray length : "+MinSubarray(arr,k));
     }
}