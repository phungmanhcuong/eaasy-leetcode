class Solution:
    def numOfUnplacedFruits(self, fruits: List[int], baskets: List[int]) -> int:
        size = 1
        while size < len(baskets):
            size *= 2
        tree = [0] * (2 * size)  # tree[node]: largest capacity in its range (0 = used or missing)
        tree[size:size + len(baskets)] = baskets
        for i in range(size - 1, 0, -1):
            tree[i] = max(tree[2 * i], tree[2 * i + 1])
        unplaced = 0
        for f in fruits:
            if tree[1] < f:
                unplaced += 1  # no basket is big enough
                continue
            node = 1
            while node < size:
                node = 2 * node if tree[2 * node] >= f else 2 * node + 1  # prefer the left half
            tree[node] = 0  # this basket is now used
            node //= 2
            while node:
                tree[node] = max(tree[2 * node], tree[2 * node + 1])
                node //= 2
        return unplaced
