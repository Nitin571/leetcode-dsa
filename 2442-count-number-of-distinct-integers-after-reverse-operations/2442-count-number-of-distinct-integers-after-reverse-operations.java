class Solution {
    HashSet<Integer> set = new HashSet<>();
    public int countDistinctIntegers(int[] nums) {
        int n = nums.length;
        for(int i=0;i<n;i++){
            set.add(nums[i]);
        }
        for (int i = 0; i < n; i++) {
            int temp = nums[i];
            int rev = 0;
            while (temp > 0) {
                rev = rev * 10 + (temp % 10);
                temp /= 10;
            }
            set.add(rev);
        }
        return set.size();
    }
}