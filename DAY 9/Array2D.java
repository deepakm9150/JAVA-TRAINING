import java.util.Scanner;
class Array2D{
    static void display(int a[][]){
        for(int i=0;i<a.length;i++){
               for(int j=0;j<a[i].length;j++){
          System.out.print(a[i][j]+" ");
       }
       System.err.println();
     }
    }

    static void rev(int arr[][]){
        System.err.println("Elements in reverse order");
         for(int i = arr.length - 1; i >= 0; i--) {
            for(int j = arr[i].length - 1; j >= 0; j--) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    static int sumof(int arr[][]){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                sum+=arr[i][j];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
            // Scanner sc=new Scanner(System.in);
            // int arr[][] = new int[3][4];
            // for(int i=0; i<arr.length; i++){
            //     for(int j=0; j<arr[i].length; j++){
            //         arr[i][j] = sc.nextInt();
            //     }
            // }
            // System.out.println("Elements in array:");
            // for(int i=0; i<3; i++){
            //     for(int j=0; j<4; j++){
            //         System.err.print(arr[i][j]+" ");
            //     }
            //     System.out.println();
            // }


            //wihout user input
            // int a[][]={ {1,2,3},
            //             {2,3,4},
            //             {4,5,7}   };
            // System.out.println("Array Elements:");
            // for(int i=0;i<a.length;i++){
            //     for(int j=0;j<a[i].length;j++){
            //         System.out.print(a[i][j]+" ");
            //     }
            //     System.err.println();
            // }

            //create 2d matrix 4x4 user input and print matrix in reverse order, sum of all matrix elements
            Scanner sc=new Scanner(System.in);
            int arr[][] =new int[4][4];
            System.err.println("Enter Array Elements");
            for(int i=0;i<arr.length;i++){
                for(int j=0;j<arr[i].length;j++){
                    arr[i][j]=sc.nextInt();
                }
            }
            rev(arr);
            System.out.println("Sum of Elements:"+sumof(arr));


            sc.close();
    }
}