class Solution {
    public int leastInterval(char[] tasks, int n) {
        int count = 0;
        Queue<Integer> heap = new PriorityQueue<>((a, b) -> b - a);
        int[] freq = new int[26];
        Queue<int[]> queue = new LinkedList<>();

        for (char t : tasks) {
            freq[t - 'A']++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) heap.offer(freq[i]);
        }

        Arrays.sort(freq);

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) queue.offer(new int[] {freq[i], 0});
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

