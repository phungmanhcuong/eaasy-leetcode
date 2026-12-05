class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode smallHead = new ListNode(); // dummy heads of the two parts
        ListNode largeHead = new ListNode();
        ListNode small = smallHead;
        ListNode large = largeHead;
        for (ListNode node = head; node != null; node = node.next) {
            if (node.val < x) {
                small.next = node;
                small = node;
            } else {
                large.next = node;
                large = node;
            }
        }
        large.next = null; // the last node of the second part may still point into the first part
        small.next = largeHead.next;
        return smallHead.next;
    }
}
