class trianglepattern {
    public static void main(String[] args){
        // //PATTERN 1
        // int n=4;
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(i+" ");
        //     }
        //     System.out.println();
        // }
        // System.out.println("================");
        // //PATTREN 2
        // int m=4;
        // for(int i=1;i<=m;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print("*"+" ");
        //     }
        //     System.out.println();
        // }
        // System.out.println("================");
        // //PATTERN 3
        // int num=1;
        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(num+" ");
        //         num++;
        //     }
        //     System.out.println();
        // }
        // System.out.println("================");

        // //PATTERN 4
        // int x=4;
        // for(int i=1;i<=x;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();
        // }

        // System.out.println("================");

        // //PATTERN 5
        // int y=4;
        // for(int i=1;i<=y;i++){
        //     for(int j=1;j<=i;j++){
        //         if((i+j)%2==0){System.out.print("1"+" ");}
        //         else{System.out.print("0"+" ");} 
        //     }
        //     System.out.println();
        // }

        // System.out.println("================");
        // PATTERN 6
        int p=4;
        for(int i=1;i<=p;i++){
            for(int j=1;j<=p;j++){
                if(i==1 || i==p || j==1|| j==p){
                    System.out.print("*");
                }
                else{System.out.print(" ");}
            }
            System.out.println();

           
        }   
    }
    
}
