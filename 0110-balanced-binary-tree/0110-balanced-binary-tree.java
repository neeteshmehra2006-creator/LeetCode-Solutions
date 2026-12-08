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

    public int Depth(TreeNode root) {
        if (root == null)return 0;

        int lh = Depth(root.left);
        int rh = Depth(root.right);

        return 1 + Math.max(rh, lh);
    }

    public boolean isBalanced(TreeNode root) {
        if(root == null)return true;
        
        int lh = Depth(root.left);
        int rh = Depth(root.right);

        if (Math.abs(lh - rh) > 1) {
            return false;
        } 
        boolean left = isBalanced(root.left);
        boolean right = isBalanced(root.right);

        return left && right;
    }
}