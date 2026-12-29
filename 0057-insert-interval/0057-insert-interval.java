class Solution {
    public int[][] insert(int[][] intervals, int[] ne) {
        ArrayList<int[]> ans = new ArrayList<>();
        int i = 0; 
        int n = intervals.length;
        int a = ne[0];
        int b = ne[1];
        // leftmost non-overlapping
        while(i<n && intervals[i][1]<a){
            ans.add(intervals[i]);
            i++;
        }
        //overlapping part
        int min = a;
        int max = b;
        while(i<n && ((intervals[i][0]>=min && intervals[i][1]<=max)||(intervals[i][0] <= min && min <= intervals[i][1]) ||(intervals[i][0] <= max && max <= intervals[i][1]))){
            min = Math.min(min,intervals[i][0]);
            max=Math.max(max,intervals[i][1]);
            i++;
        }
        ans.add(new int[]{min,max});
        //rightmost non-overlapping
        while(i<n){
            ans.add(intervals[i]);
            i++;
        }
        int[][] aa = new int[ans.size()][2];
        for(int j=0;j<ans.size();j++){
            aa[j][0]=ans.get(j)[0];
            aa[j][1]=ans.get(j)[1];
        }
        return aa; 
    }
}