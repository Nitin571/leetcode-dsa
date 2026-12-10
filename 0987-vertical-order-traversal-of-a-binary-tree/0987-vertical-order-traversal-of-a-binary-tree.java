
class Solution {
    static class Info {
        TreeNode node;
        int row;
        int col;

        public Info(TreeNode node, int row, int col) {
            this.node = node;
            this.row = row;
            this.col = col;
        }
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        Queue<Info> q = new LinkedList<>();

        TreeMap<Integer, List<int[]>> map = new TreeMap<>();

        q.add(new Info(root, 0, 0));

        while(!q.isEmpty()) {
            Info curr = q.remove();

            TreeNode node = curr.node;
            int row = curr.row;
            int col = curr.col;

            if(!map.containsKey(col)) {
                map.put(col, new ArrayList<>());
            }

            map.get(col).add(new int[]{row, node.val});

            if(node.left != null) {
                q.add(new Info(node.left, row + 1, col - 1));
            }

            if(node.right != null) {
                q.add(new Info(node.right, row + 1, col + 1));
            }
        }

        List<List<Integer>> ans = new ArrayList<>();

        for(int col : map.keySet()) {
            List<int[]> list = map.get(col);

            list.sort((a, b) -> {
                if(a[0] == b[0])
                    return a[1] - b[1];

                return a[0] - b[0];
            });

            ArrayList<Integer> temp = new ArrayList<>();

            for(int[] arr : list) {
                temp.add(arr[1]);
            }

            ans.add(temp);
        }

        return ans;
    }
}
