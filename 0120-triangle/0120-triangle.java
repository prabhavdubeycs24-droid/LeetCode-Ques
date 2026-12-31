class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        if(n==1){
            return triangle.get(0).get(0);
        }
        int[][] dp = new int[n][n];
        int min = Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            for(int j=0;j<triangle.get(i).size();j++){
                if(i==0){
                    dp[i][j]=triangle.get(i).get(j);
                }
                else{
                    if(i==j){
                        dp[i][j]=triangle.get(i).get(j)+ dp[i-1][j-1];
                    }
                    else if(j==0){
                        dp[i][j]=triangle.get(i).get(j)+dp[i-1][j];
                    }
                    else{
                        dp[i][j]=triangle.get(i).get(j)+Math.min(dp[i-1][j-1],dp[i-1][j]);
                    }
                }
                if(i==n-1){
                    min=Math.min(min,dp[i][j]);
                }
            }
        }
        return min;
    }
}