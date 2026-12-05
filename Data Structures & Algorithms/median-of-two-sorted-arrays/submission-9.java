class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int[] shortArr = nums1, longArr = nums2;
        if (m > n) {
            shortArr = nums2;
            longArr = nums1;
        }
        int len = m + n;
        int half = len / 2;
        int l = 0, r = shortArr.length;

        while (l <= r) {
            int shortMid = (l + r) / 2;
            int longIdx = half - shortMid;

            double shortLeft = shortMid > 0 ? shortArr[shortMid - 1] : Integer.MIN_VALUE;
            double shortRight = shortMid < shortArr.length ? shortArr[shortMid] : Integer.MAX_VALUE;
            double longLeft = longIdx > 0 ? longArr[longIdx - 1] : Integer.MIN_VALUE;
            double longRight = longIdx < longArr.length ? longArr[longIdx] : Integer.MAX_VALUE;

            if (shortLeft <= longRight && longLeft <= shortRight) {
                if (len % 2 == 0) {
                    return (Math.max(shortLeft, longLeft) + Math.min(shortRight, longRight)) / 2;
                }    
                return Math.min(shortRight, longRight);
            }

            // long partition is too large -> shrink it by enlarge short partition
            if (longLeft > shortRight) l = shortMid + 1;
            // Else, shrink the short partition
            else r = shortMid - 1;
        }
        return -1;
    }
}