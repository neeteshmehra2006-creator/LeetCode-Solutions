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

    public Double isAvg(List<Integer> li) {
        Double sum = 0.0;

        for (int i = 0; i < li.size(); i++) {
            sum = sum + li.get(i);
        }

        return sum / li.size();
    }

    public void ishelper(TreeNode root, List<Double> li) {

        if (root == null) {
            return;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {

            int size = q.size();
            List<Integer> cl = new ArrayList<>();

            while (size != 0) {

                TreeNode front = q.poll();
                cl.add(front.val);

                if (front.left != null)
                    q.offer(front.left);

                if (front.right != null)
                    q.offer(front.right);

                size--;
            }

            Double n = isAvg(cl);
            li.add(n);
        }
    }

    public List<Double> averageOfLevels(TreeNode root) {

        List<Double> fl = new ArrayList<>();
        ishelper(root, fl);

        return fl;
    }
}
