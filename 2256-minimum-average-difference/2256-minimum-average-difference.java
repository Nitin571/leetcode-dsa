class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            // Left-side sum
            prefixSum += nums[i];

            long first = prefixSum / (i + 1);

            long last = 0;

            // Right side exists
            if (i != n - 1) {
                long rightSum = totalSum - prefixSum;
                last = rightSum / (n - i - 1);
            }

            long diff = Math.abs(first - last);

            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}