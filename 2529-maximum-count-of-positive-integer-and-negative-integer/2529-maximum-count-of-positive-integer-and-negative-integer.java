class Solution {
    public int maximumCount(int[] nums) {
        int n = nums.length;
        int low = 0;
        int high = n - 1;
        int neg = 0;
        int pos = 0;

        // Count negative numbers
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] < 0) {
                neg = mid + 1;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        low = 0;
        high = n - 1;

        // Count positive numbers
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] > 0) {
                pos = n - mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return Math.max(neg, pos);
    }
}