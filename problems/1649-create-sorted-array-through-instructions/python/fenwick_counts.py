class Solution:
    def createSortedArray(self, instructions: List[int]) -> int:
        size = max(instructions)
        tree = [0] * (size + 1)  # Fenwick tree: how many of each value were inserted

        def count(x: int) -> int:  # how many inserted values are <= x
            s = 0
            while x > 0:
                s += tree[x]
                x -= x & -x
            return s

        cost = 0
        for i, x in enumerate(instructions):
            smaller = count(x - 1)
            larger = i - count(x)  # inserted so far minus those <= x
            cost += min(smaller, larger)  # move past whichever side is shorter
            j = x
            while j <= size:
                tree[j] += 1
                j += j & -j
        return cost % 1_000_000_007
