class Solution {
    public boolean canFinish(int num, int[][] pre) {
        List<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<num;i++){
            ArrayList<Integer> al = new ArrayList<>();
            adj.add(al);
        }
        for(int i=0;i<pre.length;i++){
            int a = pre[i][0];
            int b = pre[i][1];
            adj.get(b).add(a);
        }
        int[] indegree = new int[num];
        for(int i=0;i<adj.size();i++){
            for(int j=0;j<adj.get(i).size();j++){
                indegree[adj.get(i).get(j)]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<num;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        int count = 0; 
        while(q.size()!=0){
            int x = q.remove();
            count++;
            indegree[x]=-1;
            for(int i=0;i<adj.get(x).size();i++){
                indegree[adj.get(x).get(i)]--;
                if(indegree[adj.get(x).get(i)]==0){
                    q.add(adj.get(x).get(i));
                }
            }
        }
        if(count==num) {
            return true;
        }
        return false; 
    }
}