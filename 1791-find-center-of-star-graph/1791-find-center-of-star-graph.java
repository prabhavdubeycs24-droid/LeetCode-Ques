class Solution {
    public int findCenter(int[][] edges) {
        int x = edges[0][0];
        int y = edges[0][1];
        for(int i=1;i<edges.length;i++){
            
            if(edges[i][0]==x){
                return x;
            }
            if(edges[i][0]==y){
                return y ;
            }
            if(edges[i][1]==x){
                return x ; 
            }
            if(edges[i][1]==y){
                return y ; 
            }
        }
        return 1; 
    }
}