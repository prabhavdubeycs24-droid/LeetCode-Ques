class pair{
    int x;
    int y;
    pair(int x ,int y){
        this.x=x;
        this.y=y;
    }
}
class Solution {
    public static void bfs(boolean[][] visited,int a,int b,char[][] grid){
        Queue<pair> q = new LinkedList<>();
        pair p = new pair(a,b);
        q.add(p);
        while(q.size()!=0){
            pair pp = q.remove();
            int i = pp.x;
            int j = pp.y;
            if(i-1>=0 && grid[i-1][j]=='1' && !visited[i-1][j]){
                q.add(new pair(i-1,j));
                visited[i-1][j]=true;
            }
            if(i+1<grid.length && grid[i+1][j]=='1' && !visited[i+1][j]){
                q.add(new pair(i+1,j));
                visited[i+1][j]=true;
            }
            if(j-1>=0 && grid[i][j-1]=='1' && !visited[i][j-1]){
                q.add(new pair(i,j-1));
                visited[i][j-1]=true;
            }
            if(j+1<grid[0].length && grid[i][j+1]=='1' && !visited[i][j+1]){
                q.add(new pair(i,j+1));
                visited[i][j+1]=true;
            }
        }

    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int count = 0 ;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!visited[i][j] && grid[i][j]=='1'){
                    visited[i][j]=true;
                    bfs(visited,i,j,grid);
                    count++;
                }
            }
        }
        return count;
    }
}