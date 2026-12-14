class KthLargest {
    private int k;
    private Queue<Integer> heap;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.heap = new PriorityQueue<>();

        for (int n : nums) {
            heapPush(n);
        }    
    }
    
    public int add(int val) {
        heapPush(val);
        return this.heap.peek();
    }

    private void heapPush(int n) {
        if (this.heap.size() < k || this.heap.peek() < n) this.heap.offer(n);
        if (this.heap.size() > k) this.heap.poll();
    }
}


/**
    3   [1000   -1000]
    
    a   a   a   a
    3   5   6   7

->  3   3   3   5

heap    3   5   6

*/