class _Node:
    def __init__(self, val: int):
        self.val = val
        self.prev = self.next = None


class MyLinkedList:
    def __init__(self):
        self.head = _Node(0)  # sentinel before the first element
        self.tail = _Node(0)  # sentinel after the last element
        self.head.next, self.tail.prev = self.tail, self.head
        self.size = 0

    def _at(self, index: int) -> _Node:
        """The node at position index; index == size gives the tail sentinel. Walks from the nearer end."""
        if index <= self.size // 2:
            node = self.head.next
            for _ in range(index):
                node = node.next
        else:
            node = self.tail
            for _ in range(self.size - index):
                node = node.prev
        return node

    def get(self, index: int) -> int:
        if not 0 <= index < self.size:
            return -1
        return self._at(index).val

    def addAtHead(self, val: int) -> None:
        self.addAtIndex(0, val)

    def addAtTail(self, val: int) -> None:
        self.addAtIndex(self.size, val)

    def addAtIndex(self, index: int, val: int) -> None:
        if not 0 <= index <= self.size:
            return
        nxt = self._at(index)  # the new node goes in front of it
        node = _Node(val)
        node.prev, node.next = nxt.prev, nxt
        nxt.prev.next = node
        nxt.prev = node
        self.size += 1

    def deleteAtIndex(self, index: int) -> None:
        if not 0 <= index < self.size:
            return
        node = self._at(index)
        node.prev.next, node.next.prev = node.next, node.prev
        self.size -= 1
