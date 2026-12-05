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

    List<Integer>li = new ArrayList<>();

    public List<Integer> ishelper(TreeNode root){
        if(root != null){
            ishelper(root.left);
            li.add(root.val);
            ishelper(root.right);
        }
        return li;
    }

    public int isDifference(List<Integer>li){
        int min = Integer.MAX_VALUE;

        for(int i = 1; i<li.size(); i++){
            int diff = li.get(i)-li.get(i-1);
            min = Math.min(min,diff);
        }
        return min;
    }

    public int minDiffInBST(TreeNode root) {
        li.clear();
        ishelper(root);
        int n = isDifference(li);
        return n;
    }
}