
class Mergingarray{

    static int[] merge(int[] a, int[] b) {

        int n = a.length;
        int m = b.length;
        int[] res = new int[n + m];
        int i = 0, j = 0, k = 0;
        while (i < n && j < m) {
            if (a[i] <= b[j]) {
                res[k] = a[i];
                i++;
            } 
            else {
                res[k] = b[j];
                j++;
            }
            k++;
        }
        while (i < n) {
            res[k] = a[i];
            i++;
            k++;
        }
        while (j < m) {
            res[k] = b[j];
            j++;
            k++;
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7};
        int[] b = {2, 4, 6, 8};
        int[] ans = merge(a, b);
        for (int x : ans) {  //for each loop
            System.out.print(x + " ");
        }
    }
}