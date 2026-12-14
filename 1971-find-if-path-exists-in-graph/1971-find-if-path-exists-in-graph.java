class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int a = edges[i][0];
            int b = edges[i][1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        boolean[] visited = new boolean[n];
        Queue<Integer> q= new LinkedList<>();
        q.add(source);
        visited[source]=true;
        while(q.size()!=0){
            int x = q.remove();
            visited[x]=true;
            if(x==destination) return true;
            for(int i=0;i<adj.get(x).size();i++){
                if(!visited[adj.get(x).get(i)]){
                    q.add(adj.get(x).get(i));
                    visited[adj.get(x).get(i)]=true;
                }
            }
        }
        return false; 
    }
}