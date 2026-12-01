class Solution {
    public int rob(int[] arr) {
        int[] dp = new int[arr.length];
        dp[0]=arr[0];
        if(arr.length>1){
            dp[1]=Math.max(dp[0],arr[1]);
        }
        for(int i=2;i<arr.length;i++){
            dp[i]=Math.max(dp[i-1],arr[i]+dp[i-2]);
        }
        return dp[arr.length-1];
    }
}