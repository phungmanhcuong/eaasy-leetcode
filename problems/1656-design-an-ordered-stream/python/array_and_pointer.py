class OrderedStream:
    def __init__(self, n: int):
        self.values = [None] * (n + 2)
        self.next = 1  # the next id that has not been output yet

    def insert(self, idKey: int, value: str) -> List[str]:
        self.values[idKey] = value
        chunk = []
        while self.values[self.next] is not None:  # output everything that is now ready, in order
            chunk.append(self.values[self.next])
            self.next += 1
        return chunk
