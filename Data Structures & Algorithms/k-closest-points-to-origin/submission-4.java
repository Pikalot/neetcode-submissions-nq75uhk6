class Solution {
    public int[][] kClosest(int[][] points, int k) {
        Queue<int[]> heap = new PriorityQueue<>((a, b) -> sqrDis(b) - sqrDis(a));

        for (int[] p : points) {
            int d = sqrDis(p);
            if (heap.size() < k || d < sqrDis(heap.peek())) heap.offer(p);
            if (heap.size() > k) heap.poll();
        }

        return heap.toArray(new int[0][]);
    }

    private int sqrDis(int[] p) {
        return p[0] * p[0] + p[1] * p[1];
    }
}
