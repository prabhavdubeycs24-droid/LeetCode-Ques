class Solution {
    public boolean canPartition(int[] arr) {
        int sum = 0 ;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        if(sum%2!=0){
            return false;
        }
        int ts = sum/2;
        Boolean[][] dp = new Boolean[arr.length][ts+1];
        return helper(ts,dp,arr,0);
    }
    public static boolean helper(int ts , Boolean[][] dp, int[] arr, int i){
        if(i>=arr.length || ts<0){
            return false;
        }
        if(dp[i][ts]!=null){
            return dp[i][ts];
        }
        if(ts==0){
            return dp[i][ts]= true;
        }
        
        boolean pick = helper(ts-arr[i],dp,arr,i+1);
        boolean skip = helper(ts,dp,arr,i+1);
        if(pick==true || skip==true){
            return dp[i][ts]= true;
        }
        return dp[i][ts] = false;
    }
}