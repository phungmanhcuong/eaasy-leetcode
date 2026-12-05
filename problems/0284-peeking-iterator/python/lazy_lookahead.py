class PeekingIterator:
    def __init__(self, iterator):
        self.iterator = iterator
        self.has_peeked = False
        self.peeked = None  # filled only after a call to peek()

    def peek(self):
        """Returns the next element without consuming it."""
        if not self.has_peeked:
            self.peeked = self.iterator.next()  # take it from the source now and keep it for next()
            self.has_peeked = True
        return self.peeked

    def next(self):
        if not self.has_peeked:
            return self.iterator.next()
        self.has_peeked = False
        res, self.peeked = self.peeked, None
        return res

    def hasNext(self):
        return self.has_peeked or self.iterator.hasNext()
