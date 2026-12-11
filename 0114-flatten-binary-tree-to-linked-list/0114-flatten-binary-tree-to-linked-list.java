class Solution {

    TreeNode res;

    public void ishelper(TreeNode root) {
        if(root == null) return;

        TreeNode left = root.left;
        TreeNode right = root.right;
        res.right = root;
        res.left = null;
        res = root;

        ishelper(left);
        ishelper(right);
    }

    public void flatten(TreeNode root) {
        TreeNode dummy = new TreeNode(0);
        res = dummy;
        ishelper(root);
    }
}