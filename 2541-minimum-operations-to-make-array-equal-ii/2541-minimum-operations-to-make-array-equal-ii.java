class Solution {
    public long minOperations(int[] nums1, int[] nums2, int k) {
        long pos = 0, neg = 0;
        for (int i = 0; i < nums1.length; i++) {
            long diff = (long) nums2[i] - nums1[i];
            if (diff == 0) continue;
            if (k == 0 || diff % k != 0) return -1;
            if (diff > 0) pos += diff / k;
            else neg += -diff / k;
        }
        if (pos != neg) return -1;
        return pos;
    }
}