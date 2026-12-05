class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        Arrays.sort(nums);

        long sum = 0;
        for (int x : nums) {
            sum += x;
        }

        if (sum == k){
            return new int[0];
        } 

        long prefix = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            prefix += nums[i];

            if (prefix == k) {
                if(nums[0] == nums[n-1]){
                    return new int[0];
                }
                if (nums[n - 1] > nums[i]) {
                    int temp = nums[i];
                    nums[i] = nums[n - 1];
                    nums[n - 1] = temp;
                } else {
                    int temp = nums[0];
                    nums[0] = nums[n - 1];
                    nums[n - 1] = temp;
                }
                break;
            }
        }

        return nums;
    }
}
