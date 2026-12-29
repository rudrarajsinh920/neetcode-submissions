class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        
        int m = nums1.length;
        int n = nums2.length;
        int merged[] = new int[m + n];

        System.arraycopy(nums1, 0, merged, 0, m);
        System.arraycopy(nums2, 0, merged, m, n);
        Arrays.sort(merged);

        int total_length = merged.length;

        if (total_length % 2 == 0) {
          return (merged[total_length / 2 - 1] + merged[total_length / 2]) / 2.0;
        } else {
            return merged[total_length / 2];
        }

    }
}