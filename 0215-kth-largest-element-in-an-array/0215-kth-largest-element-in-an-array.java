class Solution {
    public int findKthLargest(int[] arr, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int ele : arr){
            pq.add(ele);
        }
        for(int i=0;i<arr.length-k;i++){
            pq.remove();
        }
        return pq.peek();
    }
}