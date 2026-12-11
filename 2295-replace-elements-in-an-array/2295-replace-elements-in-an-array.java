class Solution {
    public int[] arrayChange(int[] arr, int[][] operations) {
        int n = arr.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(arr[i],i);
        }
        int[] ans = new int[n];
        for(int j=0;j<operations.length;j++){
            if(map.containsKey(operations[j][0])){
                ans[map.get(operations[j][0])] = operations[j][1];
                map.put(operations[j][1],map.get(operations[j][0]));
                map.remove(operations[j][0]);
            }
        }
        for(int i=0;i<n;i++){
            if(ans[i]==0){
                ans[i]=arr[i];
            }
        }
        return ans;
    }
}