class MedianFinder {
    
    PriorityQueue<Integer> small,large;
    double prev_median=Double.MAX_VALUE;
    public MedianFinder() {
        small=new PriorityQueue<>(Collections.reverseOrder());
        large=new PriorityQueue<>();
    }
    
    public void addNum(int num){
        prev_median=Double.MAX_VALUE;
        small.add(num);
        if(small.size()!=large.size()) large.add(small.poll());
        else if(small.peek()>large.peek()){
            large.add(small.poll());
            small.add(large.poll());
        }
    }
    
    public double findMedian() {
        if(prev_median!=Double.MAX_VALUE) return prev_median;
        int n=small.size()+large.size();
        double ans=0;
        if(n%2!=0){
            ans=(double)large.peek();
        }else ans=(double)(large.peek()+small.peek())/2;
        prev_median=ans;
        return ans;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */