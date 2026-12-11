class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        int l = 0, i = 0;
        Deque<int[]> deque = new LinkedList<>();

        for (int r = 0; r < k; r++) {
            while (!deque.isEmpty() && deque.peekLast()[0] < nums[r]) deque.pollLast();
            deque.offerLast(new int[] {nums[r], r});
        }
        res[i++] = deque.peekFirst()[0];

        for (int r = k; r < n; r++) {
            while (!deque.isEmpty() && deque.peekLast()[0] < nums[r]) deque.pollLast();

            deque.offerLast(new int[] {nums[r], r});
            l++;
            
            while (!deque.isEmpty() && deque.peekFirst()[1] < l) deque.pollFirst();
            res[i++] = deque.peekFirst()[0];
        }

        return res;
    }
}

