class Solution {
    public int search(int[] arr, int target) {
        int i = 0 ; 
        int j = arr.length-1;
        while(i<=j){
            int mid = (j-i)/2 + i ;
            if(arr[mid]==target){
                return mid;
            }
            if(arr[i]<=arr[mid]){
                if(arr[i]<=target && arr[mid]>target){
                    j=mid-1;
                }
                else{
                    i=mid+1;
                }
            }
            else{
                if(arr[mid]<target && arr[j]>=target){
                    i=mid+1;
                }
                else{
                    j=mid-1;
                }
            }
        }
        return -1;
    }
}