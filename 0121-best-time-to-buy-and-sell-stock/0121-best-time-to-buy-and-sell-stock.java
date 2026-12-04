class Solution {
    public int maxProfit(int[] arr) {
        // int buyprice = Integer.MAX_VALUE;
        // int maxprofit = 0;
        // for (int i = 0; i < prices.length; i++) {
        //     if (prices[i] < buyprice) {
        //         buyprice = prices[i];
        //     } else {
        //         int profit = prices[i] - buyprice;
        //         maxprofit = Math.max(profit, maxprofit);
        //     }
        // }
        // return maxprofit;
        int n= arr.length;
        if(n <2 ) return 0;
        // if(n  ==2 && arr[1] > arr[0]) return arr[1] - arr[0];
        int dp[] = new int[n];
       
        int min = Integer.MAX_VALUE; 
        int max = Integer.MIN_VALUE;

        for(int i= 0;i<n;i++){
            min =  Math.min(min, arr[i]);
            dp[i] = arr[i] - min; 
            max = Math.max(dp[i] , max);
             
        }
        return max;
        
    }
}
