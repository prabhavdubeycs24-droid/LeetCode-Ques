class Solution {
    public static void bfs(int idx , int[] visited,int[][] graph){
        Queue<Integer> q = new LinkedList<>();
        q.add(idx);
        visited[idx]=1;
        while(q.size()!=0){
            int x = q.remove();
            for(int i=0;i<graph[x].length;i++){
                if(visited[graph[x][i]]==visited[x]){
                    flag=false;
                }
                if(visited[graph[x][i]]==0){
                    q.add(graph[x][i]);
                    if(visited[x]==2){
                        visited[graph[x][i]]=1;
                    }
                    else{
                        visited[graph[x][i]]=2;
                    }
                }
            }
        }
    }
    public static boolean flag ;
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] visited = new int[n]; // 1 and 2 for colour rep , intially 0
        flag = true;
        for(int i=0;i<n;i++){
            if(visited[i]==0){
                bfs(i,visited,graph);
                if(!flag) return false;
            }
        }
        return true;
    }
}