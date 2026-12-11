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

    public List<Integer> ishelper(TreeNode root) {
        if (root != null) {
            ishelper(root.left);
            li.add(root.val);
            ishelper(root.right);
        }
        return li;
    }

    public int findSecondMinimumValue(TreeNode root) {
        ishelper(root);
        Collections.sort(li);
        int min = li.get(0);
        for (int i = 1; i < li.size(); i++) {
            if (li.get(i) > min) {
                return li.get(i);
            }
        }
        return -1;
    }
}