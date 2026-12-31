class Prefixsum{

    static int rangequery(int arr[],int l,int r){
        int sum=0;
        for(int i=l;i<=r;i++){
            sum+=arr[i];
        }
        return sum;
    }
    
     static int[] prefixSum(int[] arr) {

        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {

            prefix[i] = prefix[i - 1] + arr[i];
        }

        return prefix;
    }

    // Function to find range sum
    static int rangeSum(int[] prefix, int L, int R) {

        if (L == 0) {
            return prefix[R];
        }

        return prefix[R] - prefix[L - 1];
    }
    public static void main(String args[]){
        
        int[] arr = {2, 4, 1, 5, 3, 6};

        int[] prefix = prefixSum(arr);

        System.out.println(rangeSum(prefix, 1, 3));
        System.out.println(rangeSum(prefix, 2, 5));
        System.out.println(rangeSum(prefix, 0, 4));
        // System.out.println(rangequery(arr, 0, 3));  //suppose q=100 time complexity =O(n*q) 
                                                         //since one query takes O(n) time complexity
        // System.out.println(rangequery(arr, 1, 3));
        // System.out.println(rangequery(arr, 0, 4));


    }
}