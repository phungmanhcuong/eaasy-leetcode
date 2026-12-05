class Solution:
    def mergeKLists(self, lists: List[Optional[ListNode]]) -> Optional[ListNode]:
        # entries are (value, list index, node): the index breaks ties, so two nodes are never compared
        heap = [(head.val, i, head) for i, head in enumerate(lists) if head]
        heapify(heap)
        dummy = tail = ListNode()
        while heap:
            _, i, node = heappop(heap)  # the smallest of all front nodes
            tail.next = node
            tail = node
            if node.next:
                heappush(heap, (node.next.val, i, node.next))  # its successor becomes the front of that list
        return dummy.next
