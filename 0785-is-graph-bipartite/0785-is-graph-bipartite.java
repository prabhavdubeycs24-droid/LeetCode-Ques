class Solution {
    public static void bfs(int idx , int[] visited , int[][] graph){
        Queue<Integer> q = new LinkedList<>();
        q.add(idx);
        while(q.size()!=0){
            int x= q.remove();
            for(int i=0;i<graph[x].length;i++){
                if(visited[graph[x][i]]==visited[x]){
                    flag = false;
                    return;
                }
                else if(visited[graph[x][i]]==0){
                    if(visited[x]==1){
                        visited[graph[x][i]]=2;
                    }
                    else{
                        visited[graph[x][i]]=1;
                    }
                    q.add(graph[x][i]);
                }
            }
        }
    }
    static boolean flag ; 
    public boolean isBipartite(int[][] graph) {
        int v = graph.length;
        int[] visited = new int[v];
        flag = true;
        for(int i=0;i<graph.length;i++){
            if(visited[i]==0){
                visited[i]=1;
                 bfs(i,visited,graph);
            }
        }
        return flag ; 
    }
}