class pair implements Comparable<pair>{
    int node;
    int dist;
    pair(int node , int dist){
        this.node=node;
        this.dist=dist;
    }
    public int compareTo(pair p){
        return Integer.compare(this.dist,p.dist);
    }
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<ArrayList<pair>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            ArrayList<pair> al = new ArrayList<>();
            adj.add(al);
        }
        for(int i =0;i<times.length;i++){
            int a = times[i][0];
            int b = times[i][1];
            int dist = times[i][2];
            adj.get(a-1).add(new pair(b,dist));
        }
        int[] dist = new int[n];
        PriorityQueue<pair> pq = new PriorityQueue<>();
        for(int i=0;i<n;i++){
            dist[i]=Integer.MAX_VALUE;
        }
        dist[k-1]=0;
        pq.add(new pair(k,0));
        while(pq.size()!=0){
            pair p = pq.remove();
            int nn = p.node;
            int d = p.dist;
            if(dist[nn-1]>=d){
                for(int i=0;i<adj.get(nn-1).size();i++){
                    int new_dist=d+adj.get(nn-1).get(i).dist;
                    if(new_dist<dist[adj.get(nn-1).get(i).node-1]){
                        dist[adj.get(nn-1).get(i).node-1]=new_dist;
                        pq.add(new pair(adj.get(nn-1).get(i).node,new_dist));
                    }
                }
            }
        }
        int max = -1;
        for(int i=0;i<dist.length;i++){
            max=Math.max(max,dist[i]);
        }
        if(max==Integer.MAX_VALUE){
            return -1;
        }
        return max;
    }
}