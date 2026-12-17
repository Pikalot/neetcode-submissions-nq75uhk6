class Solution {
    public int leastInterval(char[] tasks, int n) {
        int count = 0;
        Queue<Integer> heap = new PriorityQueue<>((a, b) -> b - a);
        Map<Character, Integer> freq = new HashMap<>();
        Queue<int[]> queue = new LinkedList<>();

        for (char t : tasks) {
            freq.put(t, freq.getOrDefault(t, 0) + 1);
        }

        for (Character t : freq.keySet()) {
            heap.offer(freq.get(t));
        }

        while (!heap.isEmpty()) {
            int f = heap.poll();
            queue.offer(new int[] {f, 0});
        }

        while (!queue.isEmpty()) {
            if (queue.peek()[1] > count) {
                count = queue.peek()[1];
            } 
            
            int[] pair = queue.poll();
            pair[1] += n + 1;
            if (--pair[0] != 0) queue.offer(pair);
            count++;
        }
        return count;
    }
}

