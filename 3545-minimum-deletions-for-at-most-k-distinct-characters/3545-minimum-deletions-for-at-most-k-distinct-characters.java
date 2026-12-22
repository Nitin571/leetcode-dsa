class Solution {
    public int minDeletion(String s, int k) {
        int ans = 0;

        TreeMap<Character, Integer> map = new TreeMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int d = map.size() - k;

        if (d <= 0) {
            return 0;
        } else {
            List<Integer> list = new ArrayList<>(map.values());
            Collections.sort(list);

            for (int i = 0; i < d; i++) {
                ans += list.get(i);
            }
        }

        return ans;
    }
}