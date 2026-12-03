class Solution {
    static int[][] dp;
    public int uniquePaths(int m, int n) {
        dp = new int[m+1][n+1];
        for(int i=0;i<m+1;i++){
            for(int j=0;j<n+1;j++){
                dp[i][j]=-1;
            }
        }
        return helper(1,1,m,n);
    }
    public static int helper(int i,int j,int m,int n){
        if(i>m || j>n){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(i==m || j==n){
            return dp[i][j]= 1;
        }
        return dp[i][j] = helper(i+1,j,m,n)+helper(i,j+1,m,n);
    }
}