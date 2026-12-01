class Solution {
    public int nthUglyNumber(int n) {
        long[] dp = new long[n];
        dp[0]=1;
        int p2 = 0 ;
        int p3 = 0;
        int p5 = 0;
        for(int i=1;i<n;i++){
            long a = 2*dp[p2];
            long b = 3*dp[p3];
            long c = 5*dp[p5];
            long next = Math.min(a,Math.min(b,c));
            dp[i]=next;
            if(next==a){
                p2++;
            }
            if(next==b){
                p3++;
            }
            if(next==c){
                p5++;
            }
        }
        long ans = dp[n-1];
        return (int)dp[n-1];
    }
}