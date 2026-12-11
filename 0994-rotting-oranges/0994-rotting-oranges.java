class pair{
    int x ;
    int y;
    int z;
    pair(int x,int y,int z){
        this.x=x;
        this.y=y;
        this.z=z;
    }
}
class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<pair> q= new LinkedList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==2){
                    q.add(new pair(i,j,0));
                }
            }
        }
        int max = 0 ; 
        while(q.size()!=0){
            pair p = q.remove();
            int a = p.x;
            int b = p.y;
            int time = p.z;
            max=Math.max(max,time);
            time++;
            if(a-1>=0 && grid[a-1][b]==1){
                grid[a-1][b]=2;
                q.add(new pair(a-1,b,time));
            }
            if(a+1<grid.length && grid[a+1][b]==1 ){
                grid[a+1][b]=2;
                q.add(new pair(a+1,b,time));
            }
            if(b-1>=0 && grid[a][b-1]==1){
                grid[a][b-1]=2;
                q.add(new pair(a,b-1,time));
            }
            if(b+1<grid[0].length && grid[a][b+1]==1){
                grid[a][b+1]=2;
                q.add(new pair(a,b+1,time));
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    return -1;
                }
            }
        }
        return max;
    }
}