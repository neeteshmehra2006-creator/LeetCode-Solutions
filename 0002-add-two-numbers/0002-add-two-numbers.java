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
class Solution {

    public boolean isSingle(int ele){
        int count = 0;

        if(ele == 0) return true;

        while(ele != 0){
            count++;
            ele = ele / 10;
        }

        return count == 1;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode res = dummy;
        int carry = 0;

        while(l1 != null || l2 != null){

            int ele = carry;

            if(l1 != null){
                ele = ele + l1.val;
                l1 = l1.next;
            }

            if(l2 != null){
                ele = ele + l2.val;
                l2 = l2.next;
            }

            if(isSingle(ele)){
                res.next = new ListNode(ele);
                carry = 0;
            }
            else{
                int rem = ele % 10;
                carry = ele / 10;
                res.next = new ListNode(rem);
            }

            res = res.next;
        }

        if(carry != 0){
            res.next = new ListNode(carry);
        }

        return dummy.next;
    }
}