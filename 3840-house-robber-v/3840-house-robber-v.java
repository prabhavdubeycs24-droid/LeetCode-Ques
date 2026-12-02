class Solution {
    public long rob(int[] arr, int[] color) {
        int n = arr.length;
        long[] dp = new long[n];
        dp[0]=arr[0];
        long max =0 ;
        for(int i=1;i<arr.length;i++){
            if(color[i]!=color[i-1]){
                dp[i]=dp[i-1]+arr[i];
            }
            else{
                dp[i]=Math.max(max+arr[i],dp[i-1]);
            }
            max=Math.max(max,dp[i-1]);
        }
        return dp[n-1];
    }
}