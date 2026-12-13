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
    int min = Integer.MAX_VALUE;
    int count = 0;

    public void ishelper(TreeNode root) {

        if (root == null) return;
        if (root.left == null && root.right == null) {
            min = Math.min(min, count + 1);
            return;
        }
        count++;
        ishelper(root.left);
        ishelper(root.right);

        count--;
    }
    public int minDepth(TreeNode root) {
        if (root == null) return 0;
        ishelper(root);
        return min;
    }
}
