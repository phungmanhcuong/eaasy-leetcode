class Solution {
    public ListNode modifiedList(int[] nums, ListNode head) {
        Set<Integer> remove = new HashSet<>();
        for (int x : nums) {
            remove.add(x);
        }
        ListNode dummy = new ListNode(0, head); // so the head can be removed like any other node
        ListNode cur = dummy;
        while (cur.next != null) {
            if (remove.contains(cur.next.val)) {
                cur.next = cur.next.next; // unlink it
            } else {
                cur = cur.next;
            }
        }
        return dummy.next;
    }
}
