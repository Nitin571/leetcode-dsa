
class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        Arrays.sort(nums);

        long sum = 0;
        for (int x : nums) {
            sum += x;
        }

        if (sum == k) return new int[0];

        long prefix = 0;

        for (int i = 0; i < nums.length; i++) {
            prefix += nums[i];

            if (prefix == k) {

                int j = nums.length - 1;

                // Find a bigger element after i
                while (j > i && nums[j] == nums[i]) {
                    j--;
                }

                if (j > i) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                } 
                else {
                    if (nums[0] == nums[i]) {
                        return new int[0];
                    }

                    int temp = nums[0];
                    nums[0] = nums[nums.length - 1];
                    nums[nums.length - 1] = temp;
                }

                break;
            }
        }

        return nums;
    }
}
