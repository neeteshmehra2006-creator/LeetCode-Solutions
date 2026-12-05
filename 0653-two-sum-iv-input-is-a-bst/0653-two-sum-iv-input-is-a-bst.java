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
   
    public boolean isEqual(List<Integer>li , int k){
        Collections.sort(li);
        int low = 0;
        int high = li.size()-1;

        while(low < high){
            int a = li.get(low);
            int b = li.get(high);
            int c = a + b;

            if(c == k){
                return true;
            }
            else if(c > k){
                high--;
            }
            else{
                low++;
            }
        }
        return false;
    }

    public boolean findTarget(TreeNode root, int k) {
        ishelper(root);
        return isEqual(li,k);
    }
}