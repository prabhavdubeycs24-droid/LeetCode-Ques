class Solution {
    public int findTheCity(int n, int[][] edges, int d) {
        int[][] adj = new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==j){
                    adj[i][j]=0;
                }
                else{
                    adj[i][j]=Integer.MAX_VALUE;
                }
            }
        }
        for(int i=0;i<edges.length;i++){
            int from = edges[i][0];
            int to = edges[i][1];
            int cost = edges[i][2];
            adj[from][to]=cost;
            adj[to][from]=cost;
        }
        for(int i =0;i<n;i++){
            for(int j=0;j<n;j++){
                for(int k=0;k<n;k++){
                    if(adj[j][i]!=Integer.MAX_VALUE && adj[i][k]!=Integer.MAX_VALUE){
                        adj[j][k]=Math.min(adj[j][k],adj[j][i]+adj[i][k]);
                    }
                }
            }
        }
        int min = Integer.MAX_VALUE; 
        int ans = n-1;
        for(int i=0;i<n;i++){
            int count = 0 ;
            for(int j=0;j<n;j++){
                if(i==j){
                    continue;
                }
                if(adj[i][j]<=d){
                    count++;
                }
            }
            if(count<=min){
                min=count;
                ans=i;
            }
        }
        return ans;
    }
}