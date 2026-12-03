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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
      List<List<Integer>> fl = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        if (root == null) return fl;
        q.offer(root);
        int i = 0;

        while (q.isEmpty() == false) {
            int size = q.size(); //Current Queue
            List<Integer> cl = new ArrayList<>();

            while (size > 0) {
                TreeNode front = q.poll();
                cl.add(front.val);

                if (front.left != null)
                    q.offer(front.left);
                if (front.right != null)
                    q.offer(front.right);

                size--;
            }
            if(i % 2 == 0){
                fl.add(cl);
            }
            else{
                Collections.reverse(cl);
                fl.add(cl);
            }
            i++;
        }
        return fl;   
    }
}