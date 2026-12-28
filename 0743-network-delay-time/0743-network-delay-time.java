class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        int[] dist = new int[n+1];
        for(int i=1;i<=n;i++){
            dist[i]=Integer.MAX_VALUE;
        }
        dist[k]=0;
        for(int i=1;i<n;i++){
            for(int j=0;j<times.length;j++){
                int from  = times[j][0];
                int to = times[j][1];
                int cost = times[j][2];
                if(dist[from]!=Integer.MAX_VALUE && dist[to]>dist[from]+cost){
                    dist[to]=dist[from]+cost;
                }
            }
        }
        int max  = -1;
        for(int i=1;i<dist.length;i++){
            max = Math.max(max,dist[i]);
        }
        if(max==Integer.MAX_VALUE){
            return -1;
        } 
        return max; 
    }
}