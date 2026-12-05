class Node:
    __slots__ = ("key", "value", "prev", "next")

    def __init__(self, key: int = 0, value: int = 0):
        self.key = key
        self.value = value
        self.prev = None
        self.next = None


class LRUCache:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.by_key = {}
        # head <-> most recent <-> ... <-> least recent <-> tail; head and tail are placeholders
        self.head = Node()
        self.tail = Node()
        self.head.next = self.tail
        self.tail.prev = self.head

    def get(self, key: int) -> int:
        node = self.by_key.get(key)
        if node is None:
            return -1
        self._unlink(node)
        self._add_first(node)
        return node.value

    def put(self, key: int, value: int) -> None:
        node = self.by_key.get(key)
        if node is not None:
            node.value = value
            self._unlink(node)
            self._add_first(node)
            return
        if len(self.by_key) == self.capacity:
            oldest = self.tail.prev
            self._unlink(oldest)
            del self.by_key[oldest.key]  # the node stores its key for this line
        node = Node(key, value)
        self.by_key[key] = node
        self._add_first(node)

    def _unlink(self, node: Node) -> None:
        node.prev.next = node.next
        node.next.prev = node.prev

    def _add_first(self, node: Node) -> None:
        node.next = self.head.next
        node.prev = self.head
        self.head.next.prev = node
        self.head.next = node
