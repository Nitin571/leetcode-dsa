class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i =0 ; i<n;i++){
            map.put(nums[i],i);
        }
        for(int  [] i : operations){
            nums[map.get(i[0])] = i[1];
            map.put(i[1], map.get(i[0]));
        }
        return nums;
    }
}