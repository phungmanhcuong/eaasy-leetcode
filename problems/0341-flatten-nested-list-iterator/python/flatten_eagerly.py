class NestedIterator:
    def __init__(self, nestedList):
        self.values = []
        self.pos = 0

        def collect(items) -> None:
            for ni in items:
                if ni.isInteger():
                    self.values.append(ni.getInteger())
                else:
                    collect(ni.getList())

        collect(nestedList)

    def next(self) -> int:
        self.pos += 1
        return self.values[self.pos - 1]

    def hasNext(self) -> bool:
        return self.pos < len(self.values)
