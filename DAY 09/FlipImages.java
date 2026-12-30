class FlipImages{
    static int[][] flipAndInvertImage(int[][] image) {
        for (int[] row : image) {
            int l = 0;
            int r = row.length - 1;

            while (l <= r) {
                int temp = row[l];
                row[l] = 1 - row[r];
                row[r] = 1 - temp;
                l++;
                r--;
            }
        }

        return image;
    }


    public static void main(String args[]){
        int mat[][]={{1, 1, 0}, {1, 0, 1}, {0, 0, 0}};
        flipAndInvertImage(mat);
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
    }
}