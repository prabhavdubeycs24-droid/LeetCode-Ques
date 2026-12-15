class pair implements Comparable<pair>{
    int node ;
    double dist ;
    pair(int node , double dist){
        this.node=node;
        this.dist=dist;
    }
    public int compareTo(pair p){
        return Double.compare(this.dist,p.dist);
    }
}
class Solution {
    public double maxProbability(int n, int[][] edges, double[] prob, int start, int end) {
        // graph 
        List<ArrayList<pair>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            ArrayList<pair> al =new ArrayList<>();
            adj.add(al);
        }
        for(int i=0;i<edges.length;i++){
            int a = edges[i][0];
            int b = edges[i][1];
            double c = prob[i];
            adj.get(a).add(new pair(b,c));
            adj.get(b).add(new pair(a,c));
        }
        // distance
        double[] dist = new double[n];
        dist[start]=1;
        // DiJ
        PriorityQueue<pair> pq = new PriorityQueue<>(Collections.reverseOrder());
        pq.add(new pair(start,1));
        while(pq.size()!=0){
            pair p = pq.remove();
            int a = p.node;
            double d = p.dist;
            if(d>=dist[a]){
                for(int i=0;i<adj.get(a).size();i++){
                    if(d*adj.get(a).get(i).dist>dist[adj.get(a).get(i).node]){
                        dist[adj.get(a).get(i).node]=d*adj.get(a).get(i).dist;
                        pq.add(new pair(adj.get(a).get(i).node,d*adj.get(a).get(i).dist));
                    }
                }
            }
        }
        int i=0;
        for(i=0;i<n;i++){
            if(i==end){
                break;
            }
        }
        return dist[i];
    }
}