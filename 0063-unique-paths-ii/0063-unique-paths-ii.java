class Solution {
    public int uniquePathsWithObstacles(int[][] og){
        int m = og.length;
        int n = og[0].length;
        int[][] dp = new int[m][n];
        if(og[0][0]==1){
            return 0;
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(og[i][j]==1){
                    dp[i][j]=0;
                }
                else{
                    if(i-1 == -1 && j-1 == -1){
                        dp[i][j]=1;
                    }
                    else if(i-1 < 0){
                        dp[i][j]=dp[i][j-1];
                    }
                    else if(j-1 < 0){
                        dp[i][j]=dp[i-1][j];
                    }
                    else{
                        dp[i][j]=dp[i-1][j] + dp[i][j-1];
                    }
                }
            }
        }
        return dp[m-1][n-1];
    }
}