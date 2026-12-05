class Solution {
    public ListNode doubleIt(ListNode head) {
        if (head.val >= 5) {
            head = new ListNode(0, head); // the result gets one more digit
        }
        for (ListNode cur = head; cur != null; cur = cur.next) {
            int carry = cur.next != null && cur.next.val >= 5 ? 1 : 0; // 5..9 doubled is 10..18
            cur.val = cur.val * 2 % 10 + carry;
        }
        return head;
    }
}
