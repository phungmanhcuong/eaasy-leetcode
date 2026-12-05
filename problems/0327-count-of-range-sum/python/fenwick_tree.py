class Solution:
    def countRangeSum(self, nums: List[int], lower: int, upper: int) -> int:
        prefix = list(accumulate(nums, initial=0))
        ordered = sorted(set(prefix))  # coordinate compression: rank = position in this list + 1
        size = len(ordered)
        tree = [0] * (size + 1)

        def query(x: int) -> int:
            total = 0
            while x > 0:
                total += tree[x]
                x -= x & -x
            return total

        count = 0
        for p in prefix:
            # earlier prefixes q with lower <= p - q <= upper, that is q in [p - upper, p - lower]
            hi = bisect_right(ordered, p - lower)  # number of distinct values <= p - lower
            lo = bisect_left(ordered, p - upper)  # number of distinct values <  p - upper
            count += query(hi) - query(lo)
            x = bisect_left(ordered, p) + 1
            while x <= size:  # record p
                tree[x] += 1
                x += x & -x
        return count
