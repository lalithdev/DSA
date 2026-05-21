class Solution {
    public int stockBuySell(int[] arr, int n) {
        int minprice=arr[0], maxprofit=0, profit=0;
        for(int i=1;i<n;i++){
            profit = arr[i] - minprice;
            minprice=Math.min(minprice, arr[i]);
            maxprofit=Math.max(maxprofit, profit);
        }
        return maxprofit;
    }
}