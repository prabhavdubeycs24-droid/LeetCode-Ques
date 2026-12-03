class Solution {
    public long mostPoints(int[][] ques) {
        int n = ques.length;
        if(n==1){
            return ques[0][0];
        }
        long[] dp =new long[n+1];
        dp[n]=0;
        dp[n-1]=ques[n-1][0];
        for(int i=n-2;i>=0;i--){
            int a = ques[i][1]+i+1 ;
            if(ques[i][1]+i+1 >= n){
                a = n;
            }
            long pick = ques[i][0] + dp[a];
            long skip = dp[i+1];
            dp[i]=Math.max(pick,skip);
        }
        return dp[0];
        
    }
}