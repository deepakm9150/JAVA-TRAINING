import java.util.Scanner;






class WrapperClass
{

    static void display(int arr[])
    {
        System.out.println("Array's Elements : ");
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    static void displayEven(int arr[])
    {
        System.out.println("Even Elements : ");
        for(int i = 0; i < arr.length; i++)
        {
            if(i%2 == 0)
            {
                System.out.print(arr[i]+" ");
            }
        }
    }

    static void displayOdd(int arr[])
    {
        System.out.println("Odd Elements : ");
        for(int i = 0; i < arr.length; i++)
        {
            if(i%2 != 0)
            {
                System.out.print(arr[i]+" ");
            }
        }
    }

    static void displayReverse(int arr[])
    {
        System.out.println("Reverse order : ");
        int sum = 0;
        for(int i = arr.length - 1; i >= 0; i--)
        {
            System.out.print(arr[i]+" ");
            sum += arr[i];
        }

        System.out.println("Sum : "+sum);
    }
    static int SumArray(int arr[]){
        int total=0;
        for(int i=0;i<arr.length;i++){
            total=total+arr[i];
        }
        return total;
    }
    public static void main(String[] args) {
        
        //int
        // ArrayList<Integer> arr = new ArrayList<>();

        // arr.add(10);
        // arr.add(20);
        // arr.add(30);
        // arr.add(55);
        // arr.add(60);

        // System.out.println(arr);

        //for loop : index based
        // index based so we easily manipulate values based
        // on index

        // for(int i = 0; i < arr.size(); i++)
        // {
        //     System.out.print(arr.get(i)+" ");
        // }

        // for each : enhanced for loop : element based

        // System.out.println();
        // for(int i : arr) // it represents value not index
        // // so manipulation is hard
        // {
        //     System.out.print(i+" ");
        // }

        // //double
        // ArrayList<Double> arr1 = new ArrayList<>();

        // //char
        // ArrayList<Character> arr2 = new ArrayList<>();

        // int arr[] = new int[5];

        // Scanner sc = new Scanner(System.in);

        // System.out.println("Input : ");
        // for(int i = 0; i < arr.length; i++)
        // {
        //     arr[i] = sc.nextInt();
        // }

        // System.out.println("Output : ");

        // for(int i = 0; i < arr.length; i++)
        // {
        //     System.out.println(arr[i]+" ");
        // }

        // System.out.println(arr[4]);

        // System.out.println("Access element at index 6 : "+arr[6]);



        //Create an array of int taking using input
        // take 6 element as user input

        // display array
        // display only element at even index
        // display only element at odd index
        // display element in reverse order
        // calculate sum of all elements

        Scanner sc = new Scanner(System.in);
        
        int arr[] = new int[6];
        System.out.println("Enter Array elements:");
        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();
        }

        display(arr);
        System.out.println();

        displayEven(arr);
        System.out.println();

        displayOdd(arr);
        System.out.println();

        displayReverse(arr);

        System.out.println("Sum:"+SumArray(arr));
        sc.close();
    }
}