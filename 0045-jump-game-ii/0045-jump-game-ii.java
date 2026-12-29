class Solution {
    public int jump(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        dp[n-1]=0;
        for(int i=n-2;i>=0;i--){
            int jump = arr[i];
            if(jump==0){
                dp[i]=Integer.MAX_VALUE;
                continue;
            }
            int min = Integer.MAX_VALUE;
            int j = 1;
            while(j+i<n && j<=jump){
                min = Math.min(min,dp[i+j]);
                j++;
            }
            if(min==Integer.MAX_VALUE){
                dp[i]=min;
            }
            else{
                dp[i]=min+1;
            }
        }
        return dp[0];
    }
}