class Solution:
    def validSubarrays(self, nums: List[int], k: int, queries: List[List[int]]) -> List[bool]:
        mask = (1 << 64) - 1

        def tag(x: int) -> int:  # splitmix64: a fixed but well-mixed 64-bit value per number
            z = (x + 0x9E3779B97F4A7C15) & mask
            z = ((z ^ (z >> 30)) * 0xBF58476D1CE4E5B9) & mask
            z = ((z ^ (z >> 27)) * 0x94D049BB133111EB) & mask
            return z ^ (z >> 31)

        n = len(nums)
        px = [0] * (n + 1)  # prefix XOR of tags
        for i, x in enumerate(nums):
            px[i + 1] = px[i] ^ tag(x)
        tree = [0] * (n + 1)  # 1 at the last position of each value seen so far

        def add(i: int, v: int) -> None:
            i += 1
            while i <= n:
                tree[i] += v
                i += i & -i

        def prefix(i: int) -> int:  # positions 0 .. i
            s, i = 0, i + 1
            while i > 0:
                s += tree[i]
                i -= i & -i
            return s

        distinct = [0] * len(queries)
        last, pos = {}, 0
        for qi in sorted(range(len(queries)), key=lambda i: queries[i][1]):
            l, r = queries[qi]
            while pos <= r:
                if nums[pos] in last:
                    add(last[nums[pos]], -1)  # only the latest copy counts
                add(pos, 1)
                last[nums[pos]] = pos
                pos += 1
            distinct[qi] = prefix(r) - prefix(l - 1)
        return [px[r + 1] == px[l] and distinct[i] == k for i, (l, r) in enumerate(queries)]  # every tag cancelled out
