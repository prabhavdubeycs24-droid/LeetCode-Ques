class pair implements Comparable<pair>{
    int x;
    int y;
    int eff ;
    pair(int x, int y, int eff){
        this.x=x;
        this.y=y;
        this.eff = eff;
    }
    public  int compareTo(pair p){
        return Integer.compare(this.eff,p.eff);
    }
}
class Solution {
    public int minimumEffortPath(int[][] heights) {
        // graph already given in matrix format
        // effort 
        int m = heights.length;
        int n = heights[0].length;
        int[][] effort = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                effort[i][j]=Integer.MAX_VALUE;
            }
        }
        effort[0][0]=0;
        PriorityQueue<pair> pq = new PriorityQueue<>();
        pq.add(new pair(0,0,0));
        while(pq.size()!=0){
            pair p = pq.remove();
            int i = p.x;
            int j = p.y;
            int ef = p.eff;
            int min = Integer.MAX_VALUE;
            if(ef<=effort[i][j]){
                if(i-1>=0){
                    int e = Math.max(Math.abs(heights[i][j]-heights[i-1][j]),ef);
                    if(e<effort[i-1][j]){
                        effort[i-1][j]=e;
                        pq.add(new pair(i-1,j,effort[i-1][j]));
                    }
                }
                if(i+1<m){
                    int e=Math.max(Math.abs(heights[i][j]-heights[i+1][j]),ef);
                    if(e<effort[i+1][j]){
                        effort[i+1][j]=e;
                        pq.add(new pair(i+1,j,effort[i+1][j]));
                    }
                }
                if(j-1>=0){
                   int e=Math.max(Math.abs(heights[i][j]-heights[i][j-1]),ef);
                   if(e<effort[i][j-1]){
                        effort[i][j-1]=e;
                        pq.add(new pair(i,j-1,effort[i][j-1]));
                    }
                }
                if(j+1<n){
                    int e=Math.max(Math.abs(heights[i][j]-heights[i][j+1]),ef);
                    if(e<effort[i][j+1]){
                        effort[i][j+1]=e;
                        pq.add(new pair(i,j+1,effort[i][j+1]));
                    }
                }
            }
        }
        return effort[m-1][n-1];
    }
}