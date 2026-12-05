class RandomizedSet:
    def __init__(self):
        self.values = []  # the elements, in no particular order
        self.index_of = {}  # value -> its position in `values`

    def insert(self, val: int) -> bool:
        if val in self.index_of:
            return False
        self.index_of[val] = len(self.values)
        self.values.append(val)
        return True

    def remove(self, val: int) -> bool:
        if val not in self.index_of:
            return False
        i = self.index_of.pop(val)
        last = self.values.pop()  # removing the last cell is O(1)
        if i < len(self.values):  # val was not the last element: the last one fills its place
            self.values[i] = last
            self.index_of[last] = i
        return True

    def getRandom(self) -> int:
        return self.values[random.randrange(len(self.values))]
