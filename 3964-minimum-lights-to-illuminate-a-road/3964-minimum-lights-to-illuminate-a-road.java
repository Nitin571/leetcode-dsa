class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];    // If diff size is n, check whether right + 1 < n before doing diff[right + 1]--.

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int cover = 0;

        for (int i = 0; i < n; i++) {
            cover += diff[i];
            diff[i] = cover;
        }

        int ans = 0;
        int extraRight = -1;

        for (int i = 0; i < n; i++) {

            // Already illuminated
            if (diff[i] > 0 || i <= extraRight) {
                continue;
            }

            // Install additional bulb at i + 1
            ans++;

            int pos = Math.min(n - 1, i + 1);
            extraRight = Math.min(n - 1, pos + 1);
        }

        return ans; 
    }
}