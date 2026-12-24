class MedianFinder {
    private Queue<Integer> minHeap;
    private Queue<Integer> maxHeap;

    public MedianFinder() {
        this.minHeap = new PriorityQueue<>();
        this.maxHeap = new PriorityQueue<>((a, b) -> b - a);
    }
    
    public void addNum(int num) {
        if (minHeap.isEmpty() || num > minHeap.peek()) minHeap.offer(num);
        else maxHeap.offer(num);

        // Redistribute weights
        if (maxHeap.size() + 1 < minHeap.size()) maxHeap.offer(minHeap.poll());
        if (maxHeap.size() > minHeap.size() + 1) minHeap.offer(maxHeap.poll());
    }
    
    public double findMedian() {
        if (minHeap.size() > maxHeap.size()) return minHeap.peek();
        if (minHeap.size() < maxHeap.size()) return maxHeap.peek();
        return (double) (minHeap.peek() + maxHeap.peek()) / 2;
    }
}

/**
    a(1)    f   a(3)    f   a(2)    f
    1       1   3       2   2       2

ds  1   3   2   =>  1   2   3
            i               
                    max     min

minHeap 3
maxHeap 2   1  

*/
