class Solution:
    def minimumCost(self, nums: List[int], k: int, dist: int) -> int:
        n = len(nums)
        vals = sorted(nums[1:])  # value ranks for the Fenwick trees
        size = len(vals)
        cnt = [0] * (size + 1)  # how many window numbers have each value rank
        tot = [0] * (size + 1)  # their total

        def change(v: int, delta: int) -> None:
            i = bisect_left(vals, v) + 1
            while i <= size:
                cnt[i] += delta
                tot[i] += delta * v
                i += i & -i

        def smallest_sum(t: int) -> int:
            """Sum of the t smallest numbers in the window."""
            pos, total, left = 0, 0, t
            step = 1 << (size.bit_length() - 1)
            while step:
                if pos + step <= size and cnt[pos + step] < left:  # take this whole block
                    pos += step
                    left -= cnt[pos]
                    total += tot[pos]
                step >>= 1
            return total + left * vals[pos]  # the rest are copies of the next value

        best = inf
        for r in range(1, n):
            change(nums[r], 1)  # index r enters the window
            if r - dist - 1 >= 1:
                change(nums[r - dist - 1], -1)  # too far from r: it leaves
            if r >= k - 1:  # the window holds at least k - 1 numbers
                best = min(best, smallest_sum(k - 1))
        return nums[0] + best
