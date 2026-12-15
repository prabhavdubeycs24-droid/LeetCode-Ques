class pair{
    int x;
    int y;
    pair(int x, int y){
        this.x=x;
        this.y=y;
    }
}
class Solution {
    public static void bfs(int i,int j,boolean[][] visited,int[][] land,int[] arr){
        Queue<pair> q = new LinkedList<>();
        q.add(new pair(i,j));
        visited[i][j]=true;
        arr[0]=i;
        arr[1]=j;
        int maxi = -1;
        int maxj = -1;
        while(q.size()!=0){
            pair p = q.remove();
            int a = p.x;
            int b = p.y;
            maxi=Math.max(maxi,a);
            maxj=Math.max(maxj,b);
            if(a-1>=0 && land[a-1][b]==1 && !visited[a-1][b]){
                visited[a-1][b]=true;
                q.add(new pair(a-1,b));
            }
            if(a+1<land.length && land[a+1][b]==1 && !visited[a+1][b]){
                visited[a+1][b]=true;
                q.add(new pair(a+1,b));
            }
            if(b-1>=0 && land[a][b-1]==1 && !visited[a][b-1]){
                visited[a][b-1]=true;
                q.add(new pair(a,b-1));
            }
            if(b+1<land[0].length && land[a][b+1]==1 && !visited[a][b+1]){
                visited[a][b+1]=true;
                q.add(new pair(a,b+1));
            }
        }
        arr[2]=maxi;
        arr[3]=maxj;
    }
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        boolean visited[][] = new boolean[m][n];
        ArrayList<int[]> ans = new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(!visited[i][j] && land[i][j]==1){
                    int[] arr = new int[4];
                    bfs(i,j,visited,land,arr);
                    ans.add(arr);
                }
            }
        }
        int[][] ansa = new int[ans.size()][4];
        for(int i=0;i<ans.size();i++){
            ansa[i][0]=ans.get(i)[0];
            ansa[i][1]=ans.get(i)[1];
            ansa[i][2]=ans.get(i)[2];
            ansa[i][3]=ans.get(i)[3];
        }
        return ansa;
    }
}