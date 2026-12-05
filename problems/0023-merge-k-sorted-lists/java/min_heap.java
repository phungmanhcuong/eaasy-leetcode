class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> heap = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        for (ListNode head : lists) {
            if (head != null) {
                heap.add(head); // the heap holds the first unused node of each list
            }
        }
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        while (!heap.isEmpty()) {
            ListNode node = heap.poll(); // the smallest of all front nodes
            tail.next = node;
            tail = node;
            if (node.next != null) {
                heap.add(node.next); // its successor becomes the front of that list
            }
        }
        return dummy.next;
    }
}
