class Solution {
    public static int helper(int i , int[] coins , int amount , int[][] dp){
        if(i>=coins.length){
            return Integer.MAX_VALUE;
        }
        if(amount<0){
            return Integer.MAX_VALUE;
        }
        if(dp[i][amount]!=-1){
            return dp[i][amount];
        }
        if(amount==0){
            return dp[i][amount]= 0 ;
        }
        int skip = helper(i+1,coins,amount,dp);
        int y =  helper(i,coins,amount-coins[i],dp);
        if(y==Integer.MAX_VALUE){
            return dp[i][amount]= skip;
        }
        return dp[i][amount] = Math.min(skip,y+1);
    }
    public int coinChange(int[] coins, int amount) {
        int[][] dp = new int[coins.length][amount+2];
        for(int i=0;i<coins.length;i++){
            for(int j=0;j<amount+1;j++){
                dp[i][j]=-1;
            }
        }
        int ans =  helper(0,coins,amount,dp);
        if(ans==Integer.MAX_VALUE){
            return -1;
        }
        return ans;
    }
}