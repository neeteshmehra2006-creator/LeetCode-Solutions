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

    public List<Integer> ishelper(TreeNode root,List<Integer>li){
        if(root != null){
            ishelper(root.left,li);
            li.add(root.val);
            ishelper(root.right,li);
        }
        return li;
    }

    public TreeNode CreatBST(List<Integer>li,int low,int high){
        if(low > high){
            return null;
        }
        int mid = low + (high - low)/2;
        TreeNode root = new TreeNode(li.get(mid));
        root.left = CreatBST(li,low,mid-1);
        root.right = CreatBST(li,mid+1,high);

        return root;
    } 

    public TreeNode insertIntoBST(TreeNode root, int val) {
      List<Integer>li = new ArrayList<>();
      ishelper(root,li);  
      li.add(val);
      Collections.sort(li);

      return CreatBST(li,0,li.size()-1);
    }
}