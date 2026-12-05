class Solution:
    def shadowPairs(self, nums: List[int]) -> int:
        n = len(nums)
        sorted_vals = sorted(nums)
        rank = [bisect_left(sorted_vals, x) + 1 for x in nums]  # equal values share a rank
        tree = [0] * (n + 1)

        def add(i: int, v: int) -> None:
            while i <= n:
                tree[i] += v
                i += i & -i

        def prefix(i: int) -> int:
            s = 0
            while i > 0:
                s += tree[i]
                i -= i & -i
            return s

        def below(v) -> int:  # ranks 1 .. below(v) hold values < v
            return bisect_left(sorted_vals, v)

        total = 0
        stack = [(0, n - 1)]
        while stack:  # each half is counted on its own; the order of the halves does not matter
            lo, hi = stack.pop()
            if lo >= hi:
                continue
            mid = (lo + hi) // 2
            stack.append((lo, mid))
            stack.append((mid + 1, hi))
            left, seen = [], []  # cap: smallest value > v_i among nums[i + 1 .. mid]
            for i in range(mid, lo - 1, -1):
                k = bisect_right(seen, nums[i])
                left.append((seen[k] if k < len(seen) else inf, rank[i]))
                insort(seen, nums[i])
            right, seen = [], []  # floor: largest value < v_j among nums[mid + 1 .. j - 1]
            for j in range(mid + 1, hi + 1):
                k = bisect_left(seen, nums[j])
                right.append((nums[j], seen[k - 1] if k else -inf))
                insort(seen, nums[j])
            left.sort(key=lambda t: -t[0])
            right.sort(key=lambda t: -t[0])
            p, added = 0, []
            for vj, floor_j in right:  # count pairs with floor_j <= v_i < v_j <= cap_i
                while p < len(left) and left[p][0] >= vj:
                    add(left[p][1], 1)
                    added.append(left[p][1])
                    p += 1
                total += prefix(below(vj)) - (prefix(below(floor_j)) if floor_j != -inf else 0)
            for r in added:
                add(r, -1)  # clean the tree
        return total
