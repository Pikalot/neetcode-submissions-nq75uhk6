/**
p   0   4   2
    i
d   6   8   10
s   1   3   2

t   6   2.6 5
time = p/s

sort    0   1   4   7

fl1 3,3
fl2 4.5
fl3 10
*/

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int count = 0;
        double prev = 0;
        int n = position.length;
        int[][] pairs = new int[n][2];

        for (int i = 0; i < n; i++) {
            pairs[i][0] = target - position[i];
            pairs[i][1] = speed[i];
        }
        
        Arrays.sort(pairs, (a, b) -> a[0] - b[0]);
        for (int[] pair : pairs) {
            double time = (double) pair[0] / pair[1];
            if (time > prev) count++;
            prev = Math.max(prev, time);
        }

        return count;
    }
}
