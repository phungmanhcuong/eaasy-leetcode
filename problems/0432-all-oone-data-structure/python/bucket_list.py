class _Bucket:
    """All keys that currently have the same count."""

    def __init__(self, count: int):
        self.count = count
        self.keys = {}  # used as an ordered set
        self.prev = self.next = None


class AllOne:
    def __init__(self):
        self.head = _Bucket(0)  # sentinel before the smallest count
        self.tail = _Bucket(0)  # sentinel after the largest count
        self.head.next, self.tail.prev = self.tail, self.head
        self.bucket_of = {}

    def _insert_after(self, node: _Bucket, count: int) -> _Bucket:
        b = _Bucket(count)
        b.prev, b.next = node, node.next
        node.next.prev = b
        node.next = b
        return b

    def _remove_key(self, b: _Bucket, key: str) -> None:
        del b.keys[key]
        if not b.keys:  # an empty bucket leaves the list, so the ends are always real extremes
            b.prev.next, b.next.prev = b.next, b.prev

    def inc(self, key: str) -> None:
        cur = self.bucket_of.get(key)
        start = cur or self.head  # a new key behaves like one with count 0
        to = start.next
        if to is self.tail or to.count != start.count + 1:
            to = self._insert_after(start, start.count + 1)
        to.keys[key] = True
        self.bucket_of[key] = to
        if cur:
            self._remove_key(cur, key)

    def dec(self, key: str) -> None:
        cur = self.bucket_of[key]
        if cur.count == 1:
            del self.bucket_of[key]  # the count drops to 0: the key disappears
        else:
            to = cur.prev
            if to is self.head or to.count != cur.count - 1:
                to = self._insert_after(cur.prev, cur.count - 1)
            to.keys[key] = True
            self.bucket_of[key] = to
        self._remove_key(cur, key)

    def getMaxKey(self) -> str:
        return "" if self.tail.prev is self.head else next(iter(self.tail.prev.keys))

    def getMinKey(self) -> str:
        return "" if self.head.next is self.tail else next(iter(self.head.next.keys))
