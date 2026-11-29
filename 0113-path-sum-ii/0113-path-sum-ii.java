/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> al = new ArrayList<>();

        helper(root, targetSum, ans, al);

        return ans;
    }

    private void helper(TreeNode root, int targetSum,List<List<Integer>> ans, List<Integer> al) {

        if (root == null) {
            return;
        }

        al.add(root.val);
        targetSum -= root.val;

        // Check whether it is a leaf node
        if (root.left == null && root.right == null) {

            if (targetSum == 0) {
                ans.add(new ArrayList<>(al));
            }

            al.remove(al.size() - 1);   // Backtracking for leaf
            return;
        }

        helper(root.left, targetSum, ans, al);
        helper(root.right, targetSum, ans, al);

        al.remove(al.size() - 1);   // Backtracking for non-leaf
    }
}
