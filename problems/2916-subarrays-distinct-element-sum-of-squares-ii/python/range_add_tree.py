class Solution:
    def sumCounts(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        n = len(nums)
        total_t = [0] * (4 * n)  # sum of counts over a range of starts
        lazy = [0] * (4 * n)  # amount still to add to every start in the range

        def push(node, lo, hi):
            if lazy[node]:
                mid = (lo + hi) // 2
                for child, size in ((2 * node, mid - lo + 1), (2 * node + 1, hi - mid)):
                    total_t[child] += lazy[node] * size
                    lazy[child] += lazy[node]
                lazy[node] = 0

        def add(node, lo, hi, l, r):
            if r < lo or hi < l:
                return
            if l <= lo and hi <= r:
                total_t[node] += hi - lo + 1
                lazy[node] += 1
                return
            push(node, lo, hi)
            mid = (lo + hi) // 2
            add(2 * node, lo, mid, l, r)
            add(2 * node + 1, mid + 1, hi, l, r)
            total_t[node] = total_t[2 * node] + total_t[2 * node + 1]

        def query(node, lo, hi, l, r):
            if r < lo or hi < l:
                return 0
            if l <= lo and hi <= r:
                return total_t[node]
            push(node, lo, hi)
            mid = (lo + hi) // 2
            return query(2 * node, lo, mid, l, r) + query(2 * node + 1, mid + 1, hi, l, r)

        last = {}  # the latest index of each value
        squares = answer = 0  # squares: sum over starts of (distinct count of nums[start..right])^2
        for right, x in enumerate(nums):
            start = last.get(x, -1) + 1  # starts that did not have this value yet
            counts = query(1, 0, n - 1, start, right)
            squares = (squares + 2 * counts + (right - start + 1)) % mod  # each c^2 becomes (c + 1)^2
            add(1, 0, n - 1, start, right)
            answer = (answer + squares) % mod
            last[x] = right
        return answer
