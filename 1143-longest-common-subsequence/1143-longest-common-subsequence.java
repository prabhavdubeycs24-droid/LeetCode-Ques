class Solution {
    public static int[][] dp ;
    public int longestCommonSubsequence(String t1, String t2) {
        int m = t1.length();
        int n = t2.length();
        dp=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                dp[i][j]=-1;
            }
        }
        return helper(m-1,n-1,t1,t2);
    }
    public static int helper(int i,int j,String t1 ,String t2){
        if(i==-1 || j==-1){
            return 0; 
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(t1.charAt(i)==t2.charAt(j)){
            return dp[i][j]= 1 + helper(i-1,j-1,t1,t2);
        }
        else{
            int pick = helper(i-1,j,t1,t2);
            int skip = helper(i,j-1,t1,t2);
            return dp[i][j] = Math.max(pick,skip);
        }
    }
}