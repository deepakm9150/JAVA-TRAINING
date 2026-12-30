// public class JaggedArray {
//     static void snakeOrder(int arr[][]){

//         //print only unique element
//         System.err.println("Elements in snake order");
//         for(int i=0;i<arr.length;i++){
//             if(i%2==0){
//                 for(int j=0;j<arr[i].length;j++){
//                     System.out.print(arr[i][j]+" ");
//                 }
//                 System.out.println();
//             }else{
//                 for(int j=arr[i].length-1;j>=0;j--){
//                     System.out.print(arr[i][j]+" ");
//                 }
//                 System.out.println();
//             }
//         }
//     }
//     public static void main(String[] args) {
//     //     int arr[][] = new int[3][];
//     //     arr[0] = new int[2];
//     //     arr[1] = new int[3];
//     //     arr[2] = new int[4];


//     //     arr[0][0] = 1;
//     //     arr[0][1] = 2;
//     //     arr[1][0] = 3;
//     //     arr[1][1] = 4;
//     //     arr[1][2] = 5;
//     //     arr[2][0] = 6;
//     //     arr[2][1] = 7;
//     //     arr[2][2] = 8;
//     //     arr[2][3] = 9;

//     //     for (int i = 0; i < arr.length; i++) {
//     //         for (int j = 0; j < arr[i].length; j++) {
//     //             System.out.print(arr[i][j] + " ");
//     //         }
//     //         System.out.println();
//     //     }
//     // }

//     //given a matrix,print it snake order
//     // int[][] arr = {
//     //         {10, 20, 30},
//     //         {40, 50},
//     //         {60, 70, 80, 90},
//     //         {100, 110}
//     //     };
//     // snakeOrder(arr);




//     //create 3x3 matrix and print only diagnoal elements(left and right) in O(n) time complexity
//     //  using single for loop
//     int matrix[][]={{1,2,3},
//                     {4,5,6},
//                     {7,8,9} };
    
//      int n = matrix.length;

//         for(int i = 0; i < n; i++) {
//             System.out.print(matrix[i][i] + " ");
//         }
//         System.out.println();
//         for(int i = 0; i < n; i++) {
//             System.out.print(matrix[i][n-i-1] + " ");
//         }


//     }
// }

public class JaggedArray {

    static void snakeOrder(int arr[][]) {

        System.out.println("Unique elements in snake order:");

        for (int i = 0; i < arr.length; i++) {

            if (i % 2 == 0) {

                // Left to right
                for (int j = 0; j < arr[i].length; j++) {

                    int count = 0;

                    // Check frequency in entire array
                    for (int x = 0; x < arr.length; x++) {
                        for (int y = 0; y < arr[x].length; y++) {

                            if (arr[i][j] == arr[x][y]) {
                                count++;
                            }
                        }
                    }

                    if (count == 1) {
                        System.out.print(arr[i][j] + " ");
                    }
                }

            } else {

                // Right to left
                for (int j = arr[i].length - 1; j >= 0; j--) {

                    int count = 0;

                    // Check frequency in entire array
                    for (int x = 0; x < arr.length; x++) {
                        for (int y = 0; y < arr[x].length; y++) {

                            if (arr[i][j] == arr[x][y]) {
                                count++;
                            }
                        }
                    }

                    if (count == 1) {
                        System.out.print(arr[i][j] + " ");
                    }
                }
            }
        }
    }

    public static void main(String[] args) {

        int[][] arr = {
            {10, 20, 30},
            {40, 50},
            {60, 70, 80, 90},
            {100, 110}
        };

        snakeOrder(arr);
    }
}
