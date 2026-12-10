class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        int max = nums[0], l = 0;
        Queue<int[]> queue = new LinkedList<>();
        Queue<Integer> heap = new PriorityQueue<>((a, b) -> b - a);
        int i = 0;

        for (int r = 0; r < n; r++) {
            if (heap.size() == k) {
                res[i++] = heap.peek();
                heap.remove(nums[l++]); // O(k)
            }
            heap.offer(nums[r]);
        }
        res[i] = heap.peek();
        
        return res;
    }
}

/**
    1   2   1   0   4   2   6   
        l
                r
    max 6

heap    2   1   1   0
res 2   2   4   4   6
Time = O(nk) space O(k)
*/