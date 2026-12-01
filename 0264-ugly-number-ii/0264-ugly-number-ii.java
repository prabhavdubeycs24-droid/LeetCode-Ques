class Solution {
    public int nthUglyNumber(int n) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        HashSet<Long> set = new HashSet<>();
        set.add((long)1);
        pq.add((long)1);
        for(int i=1;i<n;i++){
            long x = pq.remove();
            if(!set.contains(x*2)){
                pq.add(x*2);
                set.add(x*2);
            }
            if(!set.contains(x*3)){
                pq.add(x*3);
                set.add(x*3);
            }
            if(!set.contains(x*5)){
                pq.add(x*5);
                set.add(x*5);
            }
        }
        long ans = pq.peek();
        return (int)ans;
    }
}