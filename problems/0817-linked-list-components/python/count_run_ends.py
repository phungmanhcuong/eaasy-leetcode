class Solution:
    def numComponents(self, head: Optional[ListNode], nums: List[int]) -> int:
        chosen = set(nums)
        components = 0
        node = head
        while node:
            # the last node of a run: it is chosen and the next one (if any) is not
            if node.val in chosen and (not node.next or node.next.val not in chosen):
                components += 1
            node = node.next
        return components
