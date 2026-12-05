class _Node:
    def __init__(self, val: int):
        self.val = val
        self.next = None


class MyLinkedList:
    def __init__(self):
        self.head = _Node(0)  # sentinel: the real first node is head.next
        self.size = 0

    def _before(self, index: int) -> _Node:
        """The node just before position index (the sentinel for index 0)."""
        node = self.head
        for _ in range(index):
            node = node.next
        return node

    def get(self, index: int) -> int:
        if not 0 <= index < self.size:
            return -1
        return self._before(index).next.val

    def addAtHead(self, val: int) -> None:
        self.addAtIndex(0, val)

    def addAtTail(self, val: int) -> None:
        self.addAtIndex(self.size, val)

    def addAtIndex(self, index: int, val: int) -> None:
        if not 0 <= index <= self.size:
            return  # index == size is allowed: append
        prev = self._before(index)
        node = _Node(val)
        node.next = prev.next
        prev.next = node
        self.size += 1

    def deleteAtIndex(self, index: int) -> None:
        if not 0 <= index < self.size:
            return
        prev = self._before(index)
        prev.next = prev.next.next
        self.size -= 1
