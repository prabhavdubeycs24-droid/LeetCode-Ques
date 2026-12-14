class Solution {
    public static void bfs(int idx,boolean[] visited , List<List<Integer>> rooms){
        Queue<Integer> q = new LinkedList<>();
        q.add(idx);
        visited[idx]=true;
        while(q.size()!=0){
            int x = q.remove();
            for(int i=0;i<rooms.get(x).size();i++){
                if(!visited[rooms.get(x).get(i)]){
                    visited[rooms.get(x).get(i)]=true;
                    q.add(rooms.get(x).get(i));
                }
            }
        }
    }
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        int count = 0 ; 
        for(int i=0;i<rooms.size();i++){
            if(!visited[i]){
                if(count>=1){
                    return false;
                }
                count++;
                bfs(i,visited,rooms);
            }
        }
        return true;
    }
}