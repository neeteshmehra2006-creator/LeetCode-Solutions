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

    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> fl = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if(root == null){
            return fl;
        }

        q.offer(root);

        while (!q.isEmpty()) {
            int size = q.size();
            ArrayList<Integer> curr = new ArrayList<>();
            while (size != 0) {
                TreeNode front = q.poll();
                curr.add(front.val);

                if (front.left != null) {
                    q.offer(front.left);
                }
                if (front.right != null) {
                    q.offer(front.right);
                }
                size--;
            }
            fl.add(curr);
        }
         Collections.reverse(fl);
         return fl;
    }
}