class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        int count = 0 ; 
        int n = arr.length;
        Arrays.sort(arr,(a,b)->Integer.compare(a[1],b[1]));
        int b = arr[0][1];
        for(int i=1;i<n;i++){
            if(arr[i][0]<b){
                count++;
            }
            else{
                b=arr[i][1];
            }
        }
        return count ; 
    }
}