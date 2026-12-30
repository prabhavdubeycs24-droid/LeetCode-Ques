class Solution {
    public int rob(int[] arr) {
        int n = arr.length;
        if(n==1){
            return arr[0];
        }
        if(n==2){
            return Math.max(arr[0],arr[1]);
        }
        int[] dp1 = new int[n-1];
        int[] dp2 = new int[n-1];
        dp1[0]=arr[0];
        dp1[1]=Math.max(arr[1],arr[0]);
        for(int i =2;i<n-1;i++){
            dp1[i]=Math.max(arr[i]+dp1[i-2],dp1[i-1]);
        }
        dp2[0]=arr[1];
        dp2[1]=Math.max(arr[2],arr[1]);
        for(int i=3;i<n;i++){
            dp2[i-1]=Math.max(arr[i]+dp2[i-3],dp2[i-2]);
        }
        return Math.max(dp1[dp1.length-1],dp2[dp2.length-1]);
    }
}