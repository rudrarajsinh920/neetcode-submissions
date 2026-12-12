class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int l = 0, r = n - 1;

        while (l < r) {
           int cur_sum = nums[l] + nums[r];
            if (cur_sum > target) {
                r--;
            } else if (cur_sum < target) {
                l++;
            } else {
                return new int[] {l + 1, r + 1};
            }
        }

        return new int[0];
    }
}
