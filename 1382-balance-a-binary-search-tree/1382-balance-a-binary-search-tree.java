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

    public ArrayList<Integer> inOrder(TreeNode root,ArrayList<Integer>li) {
        if(root != null) {
            inOrder(root.left,li);
            li.add(root.val);
            inOrder(root.right,li);
        }
        return li;
    }

    public TreeNode ConstructTree(ArrayList<Integer> li, int low, int high) {
        if(low > high) {
            return null;
        }

        int mid = low + (high-low)/2;
        TreeNode root = new TreeNode(li.get(mid));
        root.left = ConstructTree(li, low, mid-1);
        root.right = ConstructTree(li, mid+1, high);

        return root;
    }
    public TreeNode balanceBST(TreeNode root) {
        ArrayList<Integer> li = new ArrayList<>();
        inOrder(root,li);
        return ConstructTree(li, 0, li.size()-1);
    }
}
