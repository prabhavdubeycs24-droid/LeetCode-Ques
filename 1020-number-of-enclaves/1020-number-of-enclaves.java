class pair{
    int x;
    int y;
    pair(int x , int y){
        this.x=x;
        this.y=y;
    }
}
class Solution {
    public int numEnclaves(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<pair> q = new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(i==0 || i==m-1 || j==0 || j==n-1){
                    if(grid[i][j]==1){
                        grid[i][j]=-1;
                        q.add(new pair(i,j));
                    }
                }
            }
        }
        while(q.size()!=0){
            pair p = q.remove();
            int i = p.x;
            int j = p.y;
            if(i-1>=0 && grid[i-1][j]==1){
                grid[i-1][j]=-1;
                q.add(new pair(i-1,j));
            }
            if(i+1<m && grid[i+1][j]==1){
                grid[i+1][j]=-1;
                q.add(new pair(i+1,j));
            }
            if(j-1>=0 && grid[i][j-1]==1){
                grid[i][j-1]=-1;
                q.add(new pair(i,j-1));
            }
            if(j+1<n && grid[i][j+1]==1){
                grid[i][j+1]=-1;
                q.add(new pair(i,j+1));
            }
        }
        int count = 0; 
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    count++;
                }
            }
        }
        return count ; 
    }
}