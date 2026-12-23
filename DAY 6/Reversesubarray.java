class Reversesubarray{

    static void reverseSubarray(int arr[], int left, int right) {

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String args[]) {

        int arr[] = {1, 2, 3, 4, 5, 6, 7}; //subarray means interneal elements like 0 t 5

        int left = 2;
        int right = 5;

        reverseSubarray(arr, left, right);

      for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
