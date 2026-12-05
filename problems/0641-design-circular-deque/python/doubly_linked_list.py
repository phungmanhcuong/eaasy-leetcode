class _Node:
    def __init__(self, val: int):
        self.val = val
        self.prev = self.next = None


class MyCircularDeque:
    def __init__(self, k: int):
        self.capacity = k
        self.size = 0
        self.head = _Node(0)  # sentinel before the front
        self.tail = _Node(0)  # sentinel after the rear
        self.head.next, self.tail.prev = self.tail, self.head

    def _insert_after(self, at: _Node, value: int) -> None:
        node = _Node(value)
        node.prev, node.next = at, at.next
        at.next.prev = node
        at.next = node
        self.size += 1

    def _remove(self, node: _Node) -> None:
        node.prev.next, node.next.prev = node.next, node.prev
        self.size -= 1

    def insertFront(self, value: int) -> bool:
        if self.isFull():
            return False
        self._insert_after(self.head, value)
        return True

    def insertLast(self, value: int) -> bool:
        if self.isFull():
            return False
        self._insert_after(self.tail.prev, value)
        return True

    def deleteFront(self) -> bool:
        if self.isEmpty():
            return False
        self._remove(self.head.next)
        return True

    def deleteLast(self) -> bool:
        if self.isEmpty():
            return False
        self._remove(self.tail.prev)
        return True

    def getFront(self) -> int:
        return -1 if self.isEmpty() else self.head.next.val

    def getRear(self) -> int:
        return -1 if self.isEmpty() else self.tail.prev.val

    def isEmpty(self) -> bool:
        return self.size == 0

    def isFull(self) -> bool:
        return self.size == self.capacity
