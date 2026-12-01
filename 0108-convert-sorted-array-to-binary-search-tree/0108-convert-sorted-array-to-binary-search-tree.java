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

    public TreeNode creatBST(int nums[],int low,int high){
        //Base Case
        if(low > high){
            return null;
        }

        int mid = low+(high - low)/2;
        TreeNode root = new TreeNode(nums[mid]);

        root.left = creatBST(nums,low,mid-1);
        root.right = creatBST(nums,mid+1,high);

        return root;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
      return creatBST(nums,0,nums.length-1);  
    }
}