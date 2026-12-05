class MedianFinder {
    PriorityQueue<Integer> pq1;
    PriorityQueue<Integer> pq2;
    public MedianFinder() {
        pq1 = new PriorityQueue<>();
        pq2 = new PriorityQueue<>(Collections.reverseOrder());
    }
    
    public void addNum(int val) {
        if(pq2.size()==0){
            pq2.add(val);
            return;
        }
        if(pq2.peek()>val){
            pq2.add(val);
        }
        else{
            pq1.add(val);
        }
        if(Math.abs(pq1.size()-pq2.size())>1){
            if(pq1.size()>pq2.size()){
                pq2.add(pq1.peek());
                pq1.remove();
            }
            else{
                pq1.add(pq2.peek());
                pq2.remove();
            }
        }
    }
    
    public double findMedian() {
        if(pq1.size()==pq2.size()){
            return ((long)pq1.peek() + pq2.peek()) / 2.0;
        }
        else{
            if(pq1.size()>pq2.size()){
                return pq1.peek();
            }
            else{
                return pq2.peek();
            }
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */