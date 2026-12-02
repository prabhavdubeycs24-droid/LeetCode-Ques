class Solution {
    public static boolean possible(int[] arr, int k , int mid){
        for(int i=0;i<arr.length;i++){
            if(arr[i]<=mid){
                k--;
                i++;
            }
            if(k==0){
                return true;
            }
        }
        return false;
    }
    public int minCapability(int[] arr, int k) {
        int n = arr.length;
        if(n==1){
            return arr[0];
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            min=Math.min(min,arr[i]);
            max=Math.max(max,arr[i]);
        }
        int i = min;
        int j = max ;
        int ans =-1;
        while(i<=j){
            int mid = (j-i)/2 +i;
            if(possible(arr,k,mid)){
                ans = mid;
                j=mid-1;
            }
            else{
                i=mid+1;
            }
        }
        return ans;

    }
}