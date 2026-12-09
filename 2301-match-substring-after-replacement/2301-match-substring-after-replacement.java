
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        char[] arr = sub.toCharArray();
        char[] st = s.toCharArray();

        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        for (int i = 0; i < mappings.length; i++) {
            map.putIfAbsent(mappings[i][0], new HashSet<>());
            map.get(mappings[i][0]).add(mappings[i][1]);
        }

        for (int i = 0; i <= st.length - arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr.length; j++) {

                if (arr[j] == st[i + j]) {
                    count++;
                }
                else {
                    if (map.containsKey(arr[j])) {
                        if (map.get(arr[j]).contains(st[i + j])) {
                            count++;
                        }
                        else {
                            break;
                        }
                    }
                    else {
                        break;
                    }
                }
            }

            if (count == arr.length) {
                return true;
            }
        }

        return false;
    }
}
