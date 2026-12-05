class Solution {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode before = list1; // the node just before position a
        for (int i = 0; i < a - 1; i++) {
            before = before.next;
        }
        ListNode after = before; // the node just after position b
        for (int i = 0; i < b - a + 2; i++) {
            after = after.next;
        }
        before.next = list2;
        ListNode tail = list2;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = after; // list2's end joins the rest of list1
        return list1;
    }
}
