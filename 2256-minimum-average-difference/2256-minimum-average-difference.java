class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        long[] suffix = new long[n];

        prefix[0] = nums[0];
        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1] + nums[i];
        }

        suffix[n-1] = nums[n-1];
        for(int i=n-2;i>=0;i--){
            suffix[i] = suffix[i+1] + nums[i];
        }
        
        long abs = Integer.MAX_VALUE;
        int ans = 0;
        for(int i=0;i<n-1;i++){
            long first = prefix[i] / (i+1);
            long last = suffix[i+1]/(n-i-1);

            if(abs > Math.abs(first-last)){
                abs = Math.abs(first-last);
                ans = i;
            }

        }
        long lstAbs = prefix[n-1]/n;
        if(abs > lstAbs){
            ans = n-1;
        }
        return ans;
    }
}