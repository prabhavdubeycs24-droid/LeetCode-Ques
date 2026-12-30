class Solution {
    public static int helper(int n , int[] dp){
        if(dp[n]!=0){
            return dp[n];
        }
        if(n==0 || n==1){
            return dp[n] = 1 ; 
        }
        return dp[n] = helper(n-1,dp)+helper(n-2,dp);
    }
    public int climbStairs(int n) {
        int[] dp = new int[n+1];
        return helper(n,dp);
    }
}