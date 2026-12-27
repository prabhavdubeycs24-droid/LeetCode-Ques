class pair{
    int x ;
    int y ;
    pair(int x , int y){
        this.x=x;
        this.y=y;
    }
}
class triplet implements Comparable<triplet>{
    int node ;
    int cost ; 
    int stop ;
    triplet(int node , int cost , int stop){
        this.node = node;
        this.cost = cost ;
        this.stop = stop;
    }
    public int compareTo(triplet t){
        return Integer.compare(this.stop,t.stop);
    }
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<ArrayList<pair>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<flights.length;i++){
            int a = flights[i][0];
            int b = flights[i][1];
            int c = flights[i][2];
            adj.get(a).add(new pair(b,c));
        }
        int[] dist = new int[n];
        for(int i=0;i<dist.length;i++){
            dist[i]=Integer.MAX_VALUE;
        }
        dist[src]=0;
        PriorityQueue<triplet> pq = new PriorityQueue<>();
        pq.add(new triplet(src,0,0));
        while(pq.size()!=0){
            triplet x= pq.remove();
            int node = x.node;
            int c = x.cost;
            int s = x.stop;
            if(s<k+1){ 
                for(pair p : adj.get(node)){
                    int tc = c+p.y;
                    if(tc<=dist[p.x]){
                        dist[p.x]=tc;
                        pq.add(new triplet(p.x,tc,s+1));
                    }
                }
            
            }
        }
        if(dist[dst]==Integer.MAX_VALUE){
            return -1;
        }
        return dist[dst];
    }
}