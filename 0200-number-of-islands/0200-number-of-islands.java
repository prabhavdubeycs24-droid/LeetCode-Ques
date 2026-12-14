class pair{
    int x;
    int y;
    pair(int x,int y){
        this.x=x;
        this.y=y;
    }
}
class Solution {
    public static void bfs(int i , int j, boolean[][] visited ,char[][] grid){
        Queue<pair> q = new LinkedList<>();
        q.add(new pair(i,j));
        visited[i][j]=true;
        while(q.size()!=0){
            pair p = q.remove();
            int a = p.x;
            int b =p.y;
            if(a-1>=0 && grid[a-1][b]=='1' && !visited[a-1][b]){
                visited[a-1][b]=true;
                q.add(new pair(a-1,b));
            }
            if(a+1<grid.length && grid[a+1][b]=='1' && !visited[a+1][b]){
                visited[a+1][b]=true;
                q.add(new pair(a+1,b));
            }
            if(b-1>=0 && grid[a][b-1]=='1' && !visited[a][b-1]){
                visited[a][b-1]=true;
                q.add(new pair(a,b-1));
            }
            if(b+1<grid[0].length && grid[a][b+1]=='1' && !visited[a][b+1]){
                visited[a][b+1]=true;
                q.add(new pair(a,b+1));
            }
        }
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int count =0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && !visited[i][j]){
                    count++;
                    bfs(i,j,visited,grid);
                }
            }
        }
        return count ; 
    }
}