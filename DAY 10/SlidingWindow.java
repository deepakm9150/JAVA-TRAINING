class SlidingWindow {
    static void fixedWindow(int arr[], int k) {
        int l = 0;

        int sum = 0;
        int maxSum = 0;

        // to decrease the size window
        // when the condition reached so that we can entrain new elements
        for (int r = 0; r < arr.length; r++) {

            sum += arr[r];

            if ((r - l + 1) == k) {
                maxSum = Math.max(sum, maxSum);
                maxSum -= arr[l];// to remove left elements from sum
                // store element when window size reached
                l++;// move left by one so that we can add new elements

            }
        }
        System.out.println(maxSum);

    }

    public static void main(String[] args) {
        int arr[] = { 100, 200, 300, 400 };
        int k = 2;
        fixedWindow(arr, k);
    }
}