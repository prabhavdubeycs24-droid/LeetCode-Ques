class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        visited[0]=true;
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        while(q.size()!=0){
            int x = q.remove();
            for(int i=0;i<rooms.get(x).size();i++){
                if(!visited[rooms.get(x).get(i)]){
                    visited[rooms.get(x).get(i)]=true;
                    q.add(rooms.get(x).get(i));
                }
            }
        }
        for(int i=0;i<visited.length;i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
}