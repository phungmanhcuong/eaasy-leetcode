class Skiplist:
    MAX_LEVEL = 16

    def __init__(self):
        # a node is [value, list of forward pointers]; the head is a sentinel present on every level
        self.head = [-1, [None] * self.MAX_LEVEL]

    def _predecessors(self, target: int) -> list:
        """For every level the last node whose value is smaller than target."""
        prev = [None] * self.MAX_LEVEL
        node = self.head
        for level in range(self.MAX_LEVEL - 1, -1, -1):
            while node[1][level] is not None and node[1][level][0] < target:
                node = node[1][level]  # run along the level
            prev[level] = node  # then drop one level down
        return prev

    def search(self, target: int) -> bool:
        candidate = self._predecessors(target)[0][1][0]
        return candidate is not None and candidate[0] == target

    def add(self, num: int) -> None:
        prev = self._predecessors(num)
        height = 1
        while height < self.MAX_LEVEL and random.random() < 0.5:
            height += 1  # each extra level with probability 1/2
        node = [num, [None] * height]
        for level in range(height):
            node[1][level] = prev[level][1][level]
            prev[level][1][level] = node

    def erase(self, num: int) -> bool:
        prev = self._predecessors(num)
        node = prev[0][1][0]
        if node is None or node[0] != num:
            return False
        for level in range(len(node[1])):
            if prev[level][1][level] is node:
                prev[level][1][level] = node[1][level]  # unlink this one node on each of its levels
        return True
