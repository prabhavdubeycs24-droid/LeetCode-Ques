class Solution {
    public static boolean ispos(int[] pos , long mid , int m){
        int last = pos[0];
        long balls=m-1;
        for(int i=1;i<pos.length;i++){
            if(balls==0){
                break;
            }
            if(pos[i]-last >= mid){
                last=pos[i];
                balls--;
            }
        }
        if(balls==0){
            return true;
        }
        return false;
    }
    public int maxDistance(int[] pos, int m) {
        Arrays.sort(pos);
        int min = Integer.MAX_VALUE;; 
        for(int i=0;i<pos.length-1;i++){
            min = Math.min(min,pos[i+1]-pos[i]);
        }
        int max = pos[pos.length-1]-pos[0];
        long i = min ;
        long j = max;
        long ans = -1;
        while(i<=j){
            long mid = (j-i)/2 + i;
            if(ispos(pos,mid,m)){
                ans=mid;
                i=mid+1;
            }
            else{
                j=mid-1;
            }
        }
        return (int)ans;
    }
}