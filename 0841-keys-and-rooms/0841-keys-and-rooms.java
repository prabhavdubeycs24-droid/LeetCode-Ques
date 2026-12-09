class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> room) {
        int n = room.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> q= new LinkedList<>();
        q.add(0);
        visited[0]=true;
        while(q.size()!=0){
            int x = q.remove();
            visited[x]=true;
            for(int ele : room.get(x)){
                if(!visited[ele]){
                    q.add(ele);
                    visited[ele]=true;
                }
            }
        }
        for(int i=0;i<n;i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
}