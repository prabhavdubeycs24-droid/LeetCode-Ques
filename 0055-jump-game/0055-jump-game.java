class Solution {
    public boolean canJump(int[] arr) {
        int n = arr.length;
        if(n==1){
            return true;
        }
        int maxreach = 0 ;
        for(int i=0;i<n-1;i++){
            if(i>maxreach){
                return false;
            }
            int jump = arr[i];
            maxreach = Math.max(maxreach,jump+i);
        }
        if(maxreach>=n-1){
            return true;
        }
        return false;
    }
}