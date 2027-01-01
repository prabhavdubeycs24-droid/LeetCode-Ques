class pair implements Comparable<pair>{
    int x ;
    int y ;
    pair(int x , int y){
        this.x=x;
        this.y=y;
    }
    public int compareTo(pair p){
        return Integer.compare(this.y,p.y);
    }
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        List<ArrayList<pair>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            ArrayList<pair> al = new ArrayList<>();
            adj.add(al);
        }
        for(int i=0;i<times.length;i++){
            int a = times[i][0];
            int b = times[i][1];
            int c = times[i][2];
            adj.get(a-1).add(new pair(b,c));
        }
        int[] dist = new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[k]=0;
        PriorityQueue<pair> pq = new PriorityQueue<>();
        pq.add(new pair(k,0));
        while(pq.size()!=0){
            pair p = pq.remove();
            int node = p.x;
            int d = p.y;
            if(d<=dist[node]){
                for(int i=0;i<adj.get(node-1).size();i++){
                    int newd = d+adj.get(node-1).get(i).y;
                    if(newd<dist[adj.get(node-1).get(i).x]){
                        pq.add(new pair(adj.get(node-1).get(i).x,newd));
                        dist[adj.get(node-1).get(i).x]=newd;
                    }
                }
            }
        }
        int max = Integer.MIN_VALUE;
        for(int i=1;i<dist.length;i++){
            max=Math.max(max,dist[i]);
        }
        if(max==Integer.MAX_VALUE){
            return -1;
        }
        return max;
    }
}