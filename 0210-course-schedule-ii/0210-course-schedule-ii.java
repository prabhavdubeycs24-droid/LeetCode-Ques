class Solution {
    public int[] findOrder(int num, int[][] pre) {
        int[] indegree = new int[num];
        List<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<num;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<pre.length;i++){
            int a = pre[i][0];
            int b = pre[i][1];
            adj.get(b).add(a);
        }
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
        ArrayList<Integer> al = new ArrayList<>();
        while(q.size()!=0){
            int x = q.remove();
            al.add(x);
            for(int i=0;i<adj.get(x).size();i++){
                indegree[adj.get(x).get(i)]--;
                if(indegree[adj.get(x).get(i)]==0){
                    q.add(adj.get(x).get(i));
                }
            }
        }
        int[] ans = new int[num];
        if(al.size()!=num){
            return new int[]{};
        }
        for(int i=0;i<num;i++){
            ans[i]=al.get(i);
        }
        return ans ; 
    }
}