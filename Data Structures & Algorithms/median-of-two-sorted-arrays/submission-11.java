class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] shortArr = nums1, longArr = nums2;
        int m = nums1.length, n = nums2.length;
        int half = (m + n) / 2;

        if (m > n) {
            shortArr = nums2;
            longArr = nums1;
        }
        int l = 0, r = shortArr.length;

        while (l <= r) {
            int sp = (l + r) / 2;
            int lp = half - sp;
            int sLeft = sp > 0 ? shortArr[sp - 1] : Integer.MIN_VALUE;
            int sRight = sp < shortArr.length ? shortArr[sp] : Integer.MAX_VALUE;
            int lLeft = lp > 0 ? longArr[lp - 1] : Integer.MIN_VALUE;
            int lRight = lp < longArr.length ? longArr[lp] : Integer.MAX_VALUE;

            if (sLeft <= lRight && lLeft <= sRight) {
                if ((m + n) % 2 != 0) {
                    return Math.min(sRight, lRight);
                }
                return (double) (Math.min(sRight, lRight) + Math.max(sLeft, lLeft)) / 2;
            }
            if (sLeft > lRight) r = sp - 1;
            else l = sp + 1;
        }
        return -1;
    }
}
