class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        int[][] ans = new int[m * n][4];
        int count = 0;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(land[i][j] == 1) {
                    int r2 = i;
                    int c2 = j;
                    while(c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }
                    while(r2 + 1 < m && land[r2+1][j] == 1){
                        r2++;
                    }

                    ans[count][0] = i;
                    ans[count][1] = j;
                    ans[count][2] = r2;
                    ans[count][3] = c2;

                    count++;

                    for(int x = i; x <= r2; x++) {
                        for(int y = j; y <= c2; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }
        return Arrays.copyOf(ans,count);

    }
}