class NestedIterator:
    def __init__(self, nestedList):
        self.stack = [[nestedList, 0]]  # one [list, position] pair per open list

    def next(self) -> int:
        self.hasNext()  # make sure the top of the stack points at an integer
        top = self.stack[-1]
        top[1] += 1
        return top[0][top[1] - 1].getInteger()

    def hasNext(self) -> bool:
        while self.stack:
            items, pos = self.stack[-1]
            if pos == len(items):
                self.stack.pop()  # this list is finished: back to the enclosing one
                continue
            if items[pos].isInteger():
                return True  # found, and NOT consumed: calling hasNext again changes nothing
            self.stack[-1][1] += 1  # step over the inner list in the outer one ...
            self.stack.append([items[pos].getList(), 0])  # ... and descend into it
        return False
