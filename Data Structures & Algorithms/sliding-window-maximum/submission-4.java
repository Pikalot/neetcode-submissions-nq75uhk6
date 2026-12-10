class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        int max = nums[0], l = 0;
        Queue<int[]> heap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        int i = 0;

        for (int r = 0; r < n; r++) {
            heap.offer(new int[] {nums[r], r});
            if (r - l + 1 == k) {
                res[i++] = heap.peek()[0];
                l++;
            }
            while (!heap.isEmpty() && heap.peek()[1] < l) {
                heap.poll();
            }
        }        
        return res;
    }
}

/**
    0   1   2   3   4   5   6
    1   2   1   0   4   2   6   
    l
            r
    max 6

heap    2,1 1,0 1,2
res 2   
Time = O(nlogk) space O(k)
*/