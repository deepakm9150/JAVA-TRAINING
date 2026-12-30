class Subarray{
    static int no_of_sa(int nums[]){
        int n=nums.length;
        return (n*(n+1)/2);
    }
    static void display_subarray(int n[]){
        for(int i=0;i<n.length;i++){
            for(int j=i;j<n.length;j++){
                for(int k=i;k<=j;k++){
                    System.out.print(n[k]+" ");
                }
                System.err.println();
            }
        }
    }

    public static void main(String args[]){
        int nums[]={1,2,3};
        System.out.println("No.of Subarrays: "+no_of_sa(nums));
        display_subarray(nums);
    }
}