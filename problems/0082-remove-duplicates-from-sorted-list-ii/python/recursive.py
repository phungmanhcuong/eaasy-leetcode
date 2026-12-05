class Solution:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return head
        if head.val != head.next.val:
            head.next = self.deleteDuplicates(head.next)  # the head is unique: keep it
            return head
        node = head
        while node and node.val == head.val:
            node = node.next  # skip the whole run that starts at the head
        return self.deleteDuplicates(node)
