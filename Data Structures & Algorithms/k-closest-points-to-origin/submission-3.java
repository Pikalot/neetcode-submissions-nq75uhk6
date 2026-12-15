class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] res = new int[k][2];
        Queue<int[]> heap = new PriorityQueue<>((a, b) -> sqrDis(b) - sqrDis(a));

        for (int[] p : points) {
            int d = sqrDis(p);
            if (heap.size() < k || sqrDis(heap.peek()) > d) heap.offer(p);
            if (heap.size() > k) heap.poll();
        }

        for (int i = 0; i < k; i++) {
            res[i] = heap.poll();
        }

        return res;
    }

    private int sqrDis(int[] p) {
        return p[0] * p[0] + p[1] * p[1];
    }
}
