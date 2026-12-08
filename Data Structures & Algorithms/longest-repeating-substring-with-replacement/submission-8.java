class Solution {
    public int characterReplacement(String s, int k) {
        int max = 0;
        int maxF = 0;
        int[] freq = new int[26];
        int l = 0;

        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            int i = c - 'A';

            freq[i]++;
            maxF = Math.max(maxF, freq[i]);
            while ((r - l + 1) - maxF > k) {
                char left = s.charAt(l);
                l++;
                freq[left - 'A']--;
            }
            max = Math.max(r - l + 1, max);
        }
        return max;
    }
}

/**

    A   A   B   A   B   B   A
                l
                            r

k   1
l   5

freq A:2    B:3
maxF    3
max     4
while k < 0, move left
    0   1   2   3   4   5   6   7   8   9
    A   A   A   B   A   B   A   A   A   A
                    l
                                        r
k   -1
l   6

    Y   X   Z   X   Y
        l
                    r

k = 2
f   Y:1 X:2 Z:1
mf  2

r - l + 1 = len
mf + k >= len 
condition:
=> len - mf <= k
*/