class Solution:
    def resultArray(self, nums: List[int]) -> List[int]:
        n = len(nums)
        ranks = sorted(nums)

        def rank(x: int) -> int:
            return bisect_right(ranks, x)  # 1-based rank of the last copy of x

        def add(tree: List[int], x: int) -> None:
            i = rank(x)
            while i <= n:
                tree[i] += 1
                i += i & -i

        def at_most(tree: List[int], x: int) -> int:
            """How many values in the tree are <= x."""
            i, s = rank(x), 0
            while i:
                s += tree[i]
                i -= i & -i
            return s

        t1, t2 = [0] * (n + 1), [0] * (n + 1)  # counts of each list's values by rank
        a, b = [nums[0]], [nums[1]]
        add(t1, nums[0])
        add(t2, nums[1])
        for x in nums[2:]:
            g1 = len(a) - at_most(t1, x)  # numbers in arr1 bigger than x
            g2 = len(b) - at_most(t2, x)
            if g1 > g2 or (g1 == g2 and len(a) <= len(b)):  # ties: the shorter list, then arr1
                a.append(x)
                add(t1, x)
            else:
                b.append(x)
                add(t2, x)
        return a + b
