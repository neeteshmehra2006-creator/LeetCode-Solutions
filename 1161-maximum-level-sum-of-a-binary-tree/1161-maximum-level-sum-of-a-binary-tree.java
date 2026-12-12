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
    public int maxLevelSum(TreeNode root) {

        ArrayList<Integer> li = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        if(root == null) return 0;
        q.offer(root);

        while (!q.isEmpty()) {

            int size = q.size();
            int sum = 0;

            while (size != 0) {

                TreeNode front = q.poll();
                sum = sum + front.val;
                if (front.left != null) {
                    q.offer(front.left);
                }
                if (front.right != null) {
                    q.offer(front.right);
                }

                size--;
            }

            li.add(sum);
        }

        int max = Integer.MIN_VALUE;
        int ans = 0;
        for(int i = 0; i < li.size(); i++) {

            if(li.get(i) > max) {
                max = li.get(i);
                ans = i + 1;
            }
        }
        return ans;
    }
}
