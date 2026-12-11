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

    public int helper(TreeNode root, int sum) {
        if(root != null) {

            if(root.left != null && root.left.left == null &&
               root.left.right == null) {

                sum = sum + root.left.val;
            }
            sum = helper(root.left, sum);
            sum = helper(root.right, sum);
        }
        return sum;
    }
    public int sumOfLeftLeaves(TreeNode root) {
        int sum = 0;
        return helper(root, sum);
    }
}