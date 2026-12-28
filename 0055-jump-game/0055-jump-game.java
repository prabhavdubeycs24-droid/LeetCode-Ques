class Solution {
    public boolean canJump(int[] arr) {
        int n = arr.length;
        boolean[] dp = new boolean[n];
        dp[n-1]=true;
        for(int i=n-2;i>=0;i--){
            int x = arr[i];
            int jump = 1;
            while(i+jump<n && jump<=x){
                if(dp[i+jump]==true){
                    dp[i]=true;
                    break;
                }
                else{
                    jump++;
                }
            }
        }
        return dp[0];
    }
}