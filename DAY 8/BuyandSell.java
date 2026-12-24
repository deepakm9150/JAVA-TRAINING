public class BuyandSell {
    //brut force method
    static int maxprofit(int prices[]){
        int max=0;
        for(int i=0;i<prices.length;i++){
            for(int j=i+1;j<prices.length;j++){
                int p=prices[j]-prices[i];
                if(p>max){
                    max=p;
                }
            }
        }

        return max; 
    }
    
    static int maxProfit(int[] prices){
        int min=prices[0];
        int maxprofit=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<min){
                min=prices[i];
            }
            int p=prices[i]-min;
            if(p>maxprofit){
                maxprofit=p;
            }
        }
        return maxprofit;
    }
    public static void main(String args[]){ 
        int prices[]={7, 1, 5, 3, 6, 4};
        System.err.println(maxprofit(prices));
        System.err.println(maxProfit(prices));
    }
    
}
