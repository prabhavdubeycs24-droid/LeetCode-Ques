class Solution {
    public int minPathCost(int[][] grid, int[][] moveCost) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int min_cost = Integer.MAX_VALUE;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0){
                    dp[i][j]=grid[i][j];
                }
                else{
                    int min = Integer.MAX_VALUE;
                    for(int k=0;k<n;k++){
                        min = Math.min(min,dp[i-1][k]+moveCost[grid[i-1][k]][j]);
                    }
                    dp[i][j]=min+grid[i][j];
                }
                if(i==m-1){
                    min_cost=Math.min(min_cost,dp[i][j]);
                }
            }
        }
        return min_cost;
    }
}