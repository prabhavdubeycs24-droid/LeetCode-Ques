class Solution {
    public int[] findOrder(int n, int[][] pre) {
        List<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            ArrayList<Integer> al = new ArrayList<>();
            adj.add(al);
        }
        int[] indegree = new int[n];
        for(int i=0;i<pre.length;i++){
            int a = pre[i][0]; // to
            int b = pre[i][1]; // from
            adj.get(b).add(a);
            indegree[a]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        ArrayList<Integer> al = new ArrayList<>();
        while(q.size()!=0){
            int x = q.remove();
            al.add(x);
            indegree[x]=-1;
            for(int i=0;i<adj.get(x).size();i++){
                indegree[adj.get(x).get(i)]--;
                if(indegree[adj.get(x).get(i)]==0){
                    q.add(adj.get(x).get(i));
                }
            }
        }
        if(al.size()==0 || al.size()!=n){
            return new int[]{};
        }
        int[] ans = new int[n];
        for(int i=0;i<al.size();i++){
            ans[i]=al.get(i);
        }
        return ans;
    }
}