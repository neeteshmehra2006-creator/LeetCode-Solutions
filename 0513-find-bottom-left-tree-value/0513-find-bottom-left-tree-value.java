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
    public int findBottomLeftValue(TreeNode root) {

       List<List<Integer>> fl = new ArrayList<>();
       Queue<TreeNode> q = new LinkedList<>();
       if(root == null){
         return 0;
       }
       q.offer(root);
       while(q.isEmpty() == false){
         int size = q.size();
         List<Integer> cl = new ArrayList<>();

         while(size != 0){
            TreeNode front = q.poll();
            cl.add(front.val);

            if(front.left != null)
             q.offer(front.left);

            if(front.right != null)
             q.offer(front.right);

            size--;
         }
         fl.add(cl);
       }
       List<Integer> list = fl.get(fl.size()-1);
       return list.get(0);
    }
}