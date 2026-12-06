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

    public List<Integer> ishelper(TreeNode root){
        if(root != null){
            ishelper(root.left);
            li.add(root.val);
            ishelper(root.right);
        }
        return li;
    }

    public boolean isCheck(List<Integer> li) {
        int n = li.size();

        for (int i = 1; i < n; i++) {
            if (li.get(i - 1) != li.get(i)) {
                return false;
            }
        }
        return true;
    }

    public boolean isUnivalTree(TreeNode root) {

        ishelper(root);
        return isCheck(li);
    }
}