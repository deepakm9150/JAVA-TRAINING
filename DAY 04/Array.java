class Array{
    public static void main(String[] args){
        // array is a collection of same data type
        // data(same type of data)
        // which data in continguouus manner
        // and its index start from 0
        // last index is n-1

        // syntax
        // datatype arrayname[] = {e1,e2,e3,....};
        // datatype[] arrayname= {e1,e2,e3,....};

        // 
        
        // for(int i = 0; i<=arr.length; i++){
        //     System.out.print(arr[i]+" ");
        // }
        // boolean arr2[]= new boolean[10];
        // for(int i = 0; i<=arr2.length; i++){
        //     System.out.print(arr2[i]+" ");
        // }


        // int arr[]={1,2,3,4,5,6,0};

        // insertion
        // deletion
        // int val=11;
        // for(int i = arr.length-1; i>0;i--){
        //     arr[i]=arr[i-1];

        // }
        // arr[0] =val;
        // for(int i =0;i<arr.length;i++){
        //     System.out.print(arr[i]+" ");

        // }

        int arr[]={1,2,3,4,5,6,0};
        int val=11;

        System.out.println("Before insertion:");
        display(arr);

        arr = insertionAtStart(arr, val);

        System.out.println("After insertion:");
        display(arr);

        
    }

    // Insertion at start
    static int[] insertionAtStart(int arr[], int val) {

        int arr1[] = new int[arr.length + 1];

        // Shift elements to the right
        for (int i = 0; i < arr.length; i++) {
            arr1[i + 1] = arr[i];
        }

        // Insert new value at index 0
        arr1[0] = val;
        return arr1;
    }

    // Display array
    static void display(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }
    //Insert at position
     static void insert(int arr[], int n, int element, int pos) {
        for(int i = n; i > pos; i--) {
            arr[i] = arr[i - 1];
        }

        arr[pos] = element;

        for(int i = 0; i <= n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
