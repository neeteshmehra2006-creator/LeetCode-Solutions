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
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
       helper(root1);
       helper(root2); 

       Collections.sort(li);
       return li;
    }
}