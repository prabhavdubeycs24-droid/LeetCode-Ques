class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        Arrays.sort(arr,(a,b)->Integer.compare(a[1],b[1]));
        int count = 0 ; 
        int lastend = arr[0][1] ; 
        for(int i=1;i<arr.length;i++){
            int start = arr[i][0];
            int end = arr[i][1];
            if(start>=lastend){
                lastend=end;
            }
            else{
                count++;
            }
            
        }
        return  count ; 
    }
}