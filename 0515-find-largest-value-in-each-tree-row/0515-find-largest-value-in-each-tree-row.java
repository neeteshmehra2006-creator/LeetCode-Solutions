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

    public int isGrater(List<Integer>li){
        int max = Integer.MIN_VALUE;
        for(int i = 0; i<li.size(); i++){
            max = Math.max(max,li.get(i));
        }
        return max;
    }
    public List<Integer> largestValues(TreeNode root) {
      List<Integer>li = new ArrayList<>();
      Queue<TreeNode>q = new LinkedList<>(); 
      if(root == null) return li;
       q.offer(root);

       while(q.isEmpty() == false){
         int size = q.size();
         List<Integer>cl = new ArrayList<>();

         while(size != 0){
            TreeNode front = q.poll();
            cl.add(front.val);
            if(front.left != null)
             q.offer(front.left);
            if(front.right != null)
             q.offer(front.right);

             size--;
         }
        int n =  isGrater(cl);
        li.add(n);
       } 
       return li;
    }
}