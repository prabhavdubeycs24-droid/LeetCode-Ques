class Solution {
    public static void bfs(int idx , boolean[] visited , int[][] arr){
        Queue<Integer> q = new LinkedList<>();
        q.add(idx);
        visited[idx]=true;
        while(q.size()!=0){
            int x = q.remove();
            for(int i=0;i<arr[x].length;i++){
                if(arr[x][i]==1 && !visited[i]){
                    visited[i]=true;
                    q.add(i);
                }
            }
        }
    }
    public int findCircleNum(int[][] arr) {
        int count = 0 ; 
        int n = arr.length;
        boolean[] visited = new boolean[n];
        for(int i=0;i<n;i++){
            if(!visited[i]){
                count++;
                bfs(i,visited,arr);
            }
        }
        return count ;
    }
}