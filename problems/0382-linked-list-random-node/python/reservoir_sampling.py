class Solution:
    def __init__(self, head: Optional[ListNode]):
        self.head = head

    def getRandom(self) -> int:
        chosen = 0
        seen = 0
        node = self.head
        while node:
            seen += 1
            if random.randrange(seen) == 0:  # probability 1 / seen
                chosen = node.val  # the current node takes over as the choice
            node = node.next
        return chosen
