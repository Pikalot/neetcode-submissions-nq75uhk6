class Solution {
    public int trap(int[] height) {
        int total = 0;
        int l = 0, r = height.length - 1;
        int maxL = height[l], maxR = height[r];

        while (l < r) {
            if (height[l] <= height[r]) {
                l++;
                maxL = Math.max(maxL, height[l]);
                total += maxL - height[l];
            }
            else {
                r--;
                maxR = Math.max(maxR, height[r]);
                total += maxR - height[r];
            }
        }
        return total;
    }
}

/**
    0   4   0   3   1   0   4   3   2   1
                        l                                   
                            r
    0   0   2   0   2   3   2   0   0   0
maxL    2
maxR    3                                     
w       
min 3
*/