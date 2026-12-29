class Solution {
    public boolean canJump(int[] arr) {
        int maxreach = 0;
        int n = arr.length;
        if(n==1) return true;
        for(int i=0;i<n-1;i++){
            if(i>maxreach){
                return false;
            }
            maxreach=Math.max(maxreach,arr[i]+i);
        }
        if(maxreach>=n-1){
            return true;
        }
        return false;
    }
}