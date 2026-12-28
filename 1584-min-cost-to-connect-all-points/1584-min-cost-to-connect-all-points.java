class triplet implements Comparable<triplet>{
    int p1;
    int parent;
    int cost ;
    triplet(int p1, int parent, int cost){
        this.p1=p1;
        this.parent=parent;
        this.cost = cost;
    }
    public int compareTo(triplet t){
        return Integer.compare(this.cost , t.cost);
    }
}
class Solution {
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<triplet> pq = new PriorityQueue<>();
        boolean[] visited = new boolean[points.length];
        pq.add(new triplet(0,-1,0));
        int sum = 0 ; 
        while(pq.size()!=0){
            triplet t = pq.remove();
            int node = t.p1;
            int parent = t.parent;
            int cost = t.cost;
            if(visited[node]) continue;
            sum = sum + cost ; 
            visited[node]=true; 
            for(int i=0;i<points.length;i++){
                if(i==node || i==parent || visited[i]){
                    continue;
                }
                int x1 = points[node][0];
                int y1 = points[node][1];
                int x2 =points[i][0];
                int y2 = points[i][1];
                int d = Math.abs(x1-x2)+Math.abs(y1-y2);
                pq.add(new triplet(i,node,d));
            }
        }
        return sum ; 
    }
}