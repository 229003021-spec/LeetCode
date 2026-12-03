class Solution {
    public int maxProfit(int[] prices) {
        int max = prices[0];
        int max_index = 0;
        int min = prices[0];
        int min_index = 0;
        int max_prof = max-min;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<min ){
                min = prices[i];
                min_index = i;

            }
            else if(prices[i]>=max || prices[i]>= min){
                if(min_index<i){
                max = prices[i];
                max_index = i;
                // int dif = max-min;
                if(max-min>max_prof)
                    max_prof = max-min;
                }
            }
        }
        if(min_index>max_index ){
            if(max_prof<=0)
                return 0;
        }

            return max_prof;
        }

    
}