class Solution {
    public int findKthLargest(int[] nums, int k) {
        Queue<Integer> heap = new PriorityQueue<>();

        for (int n : nums) {
            if (heap.size() < k || n > heap.peek()) heap.offer(n);
            if (heap.size() > k) heap.poll();
        }

        return heap.peek();
    }
}
