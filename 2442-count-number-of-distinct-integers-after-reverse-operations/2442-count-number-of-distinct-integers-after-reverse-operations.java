class Solution {
    public int countDistinctIntegers(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n*2];
        HashSet<Integer> set = new HashSet<>();

        for(int i=0;i<n;i++){
            set.add(nums[i]);
            int num = reverse(nums[i]);
            set.add(num);
        }
        return set.size();
    }

    private int reverse(int n){
        int rev = 0;
        while(n > 0){
            int last = n % 10;
            rev = rev * 10 + last;
            n = n/10;
        }
        return rev;
    }
}