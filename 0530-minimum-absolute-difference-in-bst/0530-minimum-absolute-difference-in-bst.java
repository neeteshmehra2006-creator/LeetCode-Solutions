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

    List<Integer> li = new ArrayList<>();

    public void helper(TreeNode root) {
        if (root == null) {
            return;
        }
        helper(root.left);
        li.add(root.val);
        helper(root.right);
    }

    public int getMinimumDifference(TreeNode root) {

        helper(root);
        int res = Integer.MAX_VALUE;
        for (int i = 1; i < li.size(); i++) {
            res = Math.min(res, li.get(i) - li.get(i - 1));
        }
        return res;
    }
}
