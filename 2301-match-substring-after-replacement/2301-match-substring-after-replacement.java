class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        char[] arr = sub.toCharArray();
        char[] st = s.toCharArray();

        boolean[][] map = new boolean[128][128];

        for (int i = 0; i < mappings.length; i++) {
            map[mappings[i][0]][mappings[i][1]] = true;
        }

        for (int i = 0; i <= st.length - arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == st[i + j]) {
                    count++;
                }

                else if (map[arr[j]][st[i + j]]) {
                    count++;
                }

                else {
                    break;
                }
            }

            if (count == arr.length) {
                return true;
            }
        }

        return false;
    }
}
