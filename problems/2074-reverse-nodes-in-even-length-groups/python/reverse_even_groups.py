class Solution:
    def reverseEvenLengthGroups(self, head: Optional[ListNode]) -> Optional[ListNode]:
        before = head  # the node just before the current group (group 1 never changes)
        size = 2
        while before.next:
            end, length = before, 0  # the real length: the last group may be short
            while length < size and end.next:
                end = end.next
                length += 1
            if length % 2 == 0:
                first, after = before.next, end.next
                prev, cur = after, first
                while cur is not after:  # reverse the group's links
                    cur.next, prev, cur = prev, cur, cur.next
                before.next = end  # the old last node now comes first
                before = first  # the old first node is now last
            else:
                before = end
            size += 1
        return head
