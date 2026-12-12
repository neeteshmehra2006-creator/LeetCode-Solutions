/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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

    public int isSize(ListNode temp) {
        int l = 0;
        while (temp != null) {
            l++;
            temp = temp.next;
        }
        return l;
    }

    public void isFull(int arr[], ListNode head) {
        int i = 0;
        while (head != null) {
            arr[i] = head.val;
            head = head.next;
            i++;
        }
        return;
    }

    public TreeNode creatBST(int arr[], int low, int high) {
        if (low > high) {
            return null;
        }
        int mid = (low + high) / 2;
        TreeNode root = new TreeNode(arr[mid]);

        root.left = creatBST(arr, low, mid - 1);
        root.right = creatBST(arr, mid + 1, high);

        return root;
    }

    public TreeNode sortedListToBST(ListNode head) {
        ListNode temp = head;
        int n = isSize(temp);
        int arr[] = new int[n];
        isFull(arr, head);

        TreeNode res = creatBST(arr, 0, arr.length - 1);

        return res;
    }
}