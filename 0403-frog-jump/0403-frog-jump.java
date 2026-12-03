class Solution {
    public static Boolean[][] dp ;
    public boolean canCross(int[] arr) {
        dp = new Boolean[arr.length][arr.length];
        return helper(0,1,arr);
    }
    public static boolean helper(int i , int lj , int[] arr){
        if(dp[i][lj]!=null){
            return dp[i][lj];
        }
        if(i==arr.length-1){
            return dp[i][lj] = true;
        }
        if(i==0){
            for(int j=1;j<arr.length;j++){
                if(arr[j]-arr[i]==1){
                    return dp[i][1] = helper(j,1,arr);
                }
            }
            return dp[i][1] =  false;
        }
        int a = lj-1;
        int b = lj;
        int c = lj + 1;
        boolean f1 = false;
        boolean f2 = false;
        boolean f3 = false;
        for(int j = i+1; j<arr.length;j++){
            if(arr[j]-arr[i] == a){
                f1 = helper(j,a,arr);
            }
            if(arr[j]-arr[i] == b){
                f2 = helper(j,b,arr);
            }
            if(arr[j]-arr[i]==c){
                f3 = helper(j,c,arr);
            }
            if(arr[j]-arr[i]>c){
                break;
            }
        }
        if(f1||f2||f3) return dp[i][lj] =  true;
        return dp[i][lj] =  false;
    }
}