class RandomizedCollection:
    def __init__(self):
        self.values = []  # every copy, in no particular order
        self.indices = defaultdict(set)  # value -> positions of its copies

    def insert(self, val: int) -> bool:
        self.indices[val].add(len(self.values))
        self.values.append(val)
        return len(self.indices[val]) == 1  # True when val was not present before

    def remove(self, val: int) -> bool:
        if not self.indices.get(val):
            return False
        hole = self.indices[val].pop()  # any position holding val
        last_index = len(self.values) - 1
        last = self.values[last_index]
        # move the last element into the hole; the order of these steps also covers val == last
        self.values[hole] = last
        self.indices[last].add(hole)
        self.indices[last].discard(last_index)
        self.values.pop()
        if not self.indices[val]:
            del self.indices[val]
        return True

    def getRandom(self) -> int:
        return self.values[random.randrange(len(self.values))]  # one cell per copy: weights come for free
