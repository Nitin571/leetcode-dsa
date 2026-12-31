class Solution {
    public int findCenter(int[][] edges) {
        int[] a = edges[0];
        int[] b = edges[1];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if (a[i] == b[j]) {
                    return a[i];
                }
            }
        }
        return 0;
    }
}