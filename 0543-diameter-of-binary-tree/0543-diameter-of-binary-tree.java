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
    int dia = 0;

    public int maxDepth(TreeNode root) {
        if(root == null)return 0;

        int lh = maxDepth(root.left);
        int rh = maxDepth(root.right);

        dia = Math.max(dia,lh+rh);

        return 1 + Math.max(rh,lh);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        maxDepth(root);
        return dia;
    }
}
