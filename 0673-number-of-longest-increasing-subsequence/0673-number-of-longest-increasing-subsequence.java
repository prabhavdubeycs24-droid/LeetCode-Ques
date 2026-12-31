class Solution {
    public int findNumberOfLIS(int[] arr) {
        int n = arr.length;
        int[] dp1 = new int[n];
        int[] dp2 = new int[n];
        dp1[0]=1;
        dp2[0]=1;
        for(int i=1;i<n;i++){
            int count = 1;
            int max = 0;
            for(int j=i-1;j>=0;j--){
                if(arr[j]<arr[i]){
                    if(dp1[j]>max){
                        count = dp2[j]; 
                        max=dp1[j];
                    }
                    else if(dp1[j]==max ){
                        count=count+dp2[j];
                    }
                }
                dp1[i]=max+1;
                dp2[i]=count;
            }
        }
        int max = Integer.MIN_VALUE;
        int ans = 0 ; 
        for(int i=0;i<n;i++){
            if(dp1[i]>max){
                ans=dp2[i];
                max=dp1[i];
            }
            else if(dp1[i]==max){
                ans=ans+dp2[i];
            }
        }
        return ans;
    }
}