class PeekingIterator:
    def __init__(self, iterator):
        self.iterator = iterator
        self._advance()

    def peek(self):
        """Returns the next element without consuming it."""
        return self.buffered

    def next(self):
        res = self.buffered
        self._advance()
        return res

    def hasNext(self):
        return self.has_buffered

    def _advance(self):
        self.has_buffered = self.iterator.hasNext()
        self.buffered = self.iterator.next() if self.has_buffered else None  # the element next() will return
