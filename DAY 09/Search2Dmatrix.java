class Search2Dmatrix {
    static boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[0].length;

        int l=0;
        int r=(m*n)-1;
        while(l<=r){
            int mid=(l+r)/2;

            int row=mid/n;
            int col=mid%n;
            if(matrix[row][col]==target){
                return true;
            }else if(matrix[row][col]<target){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return false;
    }

    public static void main(String args[]){  //Must be sorted 
        int matrix[][]={{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        int target=11;
        if(searchMatrix(matrix,11)){System.out.println("ELement found!");}
        else{System.out.println("Element not Foundd!");}
    }
}