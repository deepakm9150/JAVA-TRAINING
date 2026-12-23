public class Searching {

static void search(int arr[], int key){

    int f=0;
    for(int i = 0; i < arr.length; i++){
        if(arr[i] == key){
            System.out.println("Element found at index: " + i);
            f=1;
            break;
        }
    }
    if(f== 0){
        System.out.println("Element not found");
    }
 }
 //First and last occurence of element
static void oc(int arr[],int s){
    int f=1;
    int l=1;
    for(int i=0;i<arr.length;i++){
        if(arr[i]==s){
            if(f==1){
                f=i;
            }
            l=i;
        }
    }
    if(f==1){System.out.println("Element not found");}
    else{
    System.out.println("Fisrt :"+f);
    System.out.println("LAst :"+l);}
}
//count duplicates
static void count(int arr[],int s){
    int c=0;
    for(int i=0;i<arr.length;i++){
        if(arr[i]==s){
            c=c+1;
        }
    }
    System.out.println("No.of Duplicates :"+c);
}
//Large and small
static void maxMin(int arr[])
{
    int max = arr[0];
    int min = arr[0];

    for(int i = 1; i < arr.length; i++)
    {
        if(arr[i] > max)
        {
            max = arr[i];
        }

        if(arr[i] < min)
        {
            min = arr[i];
        }
    }

    System.out.println("Maximum element: " + max);
    System.out.println("Minimum element: " + min);
}

public static void main(String args[]){
    int arr[]={5,3,8,9,7,5,3};
    int t=9;
    int s=5;
    search(arr, t);
    oc(arr,s);
    count(arr, s);
    maxMin(arr);
    



}
    }
