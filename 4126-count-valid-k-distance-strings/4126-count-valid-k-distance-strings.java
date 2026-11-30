class Solution {
    public int countValidStrings(int n, int k) {
        long ans = 1;
        long mod = 1000000007;

        for(int i = 0; i < k; i++) {
            ans = (ans * 26) % mod;
        }

        for(int i = 0; i < n-k; i++) {
            ans = (ans * 25) % mod;
        }

        return (int)ans;
    }
}