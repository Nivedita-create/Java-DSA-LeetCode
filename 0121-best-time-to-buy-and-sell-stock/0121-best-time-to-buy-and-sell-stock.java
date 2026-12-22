class Solution {
    public int maxProfit(int[] ar) {
        int left =0, maxProfit = 0;
        for(int right = 1; right < ar.length; right++){
            if(ar[left]< ar[right]){
                int profit = ar[right] - ar[left];
                maxProfit = Math.max(profit, maxProfit);
            }
            else{
                left = right;
            }
        }
        return maxProfit;
    }
}