class Solution {
    public int networkDelayTime(int[][] t, int n, int k) {
        int[] dist = new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[k]=0;
        for(int i=1;i<n;i++){
            for(int j=0;j<t.length;j++){
                int from = t[j][0];
                int to = t[j][1];
                int cost = t[j][2];
                if(dist[from]!=Integer.MAX_VALUE && dist[to]>cost+dist[from]){
                    dist[to]=dist[from]+cost;
                }
            }
        }
        int max = Integer.MIN_VALUE;
        for(int i=1;i<dist.length;i++){
            max=Math.max(max,dist[i]);
        }
        if(max==Integer.MIN_VALUE || max ==Integer.MAX_VALUE){
            return -1;
        }
        return max ;
    }
}