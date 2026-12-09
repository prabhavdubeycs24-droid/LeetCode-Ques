class Solution {
    public static void bfs(int i ,boolean[] visited , int[][] arr){
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        visited[i]=true;
        while(q.size()!=0){
            int x = q.remove();
            for(int j =0 ;j<arr.length;j++){
                if(arr[x][j]==1 && !visited[j]){
                    q.add(j);
                    visited[j]=true;
                }
            }
        }
    }
    public int findCircleNum(int[][] arr) {
        int count =0 ;
        int n = arr.length;
        boolean[] visited = new boolean[n];
        for(int i=0;i<arr.length;i++){
            if(!visited[i]){
                bfs(i,visited,arr);
                count++;
            }
        }
        return count ; 
    }
}