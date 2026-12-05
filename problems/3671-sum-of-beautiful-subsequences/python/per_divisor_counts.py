class Solution:
    def totalBeauty(self, nums: List[int]) -> int:
        mod = 10**9 + 7
        max_v = max(nums)
        divisors = [[] for _ in range(max_v + 1)]
        for d in range(1, max_v + 1):
            for v in range(d, max_v + 1, d):
                divisors[v].append(d)
        by_divisor = defaultdict(list)  # multiples of d, divided by d, in array order
        for x in nums:
            for d in divisors[x]:
                by_divisor[d].append(x // d)

        def increasing(seq, top: int) -> int:
            """Number of non-empty strictly increasing subsequences of seq (values 1..top)."""
            tree = [0] * (top + 1)
            total = 0
            for v in seq:
                ways, i = 1, v - 1  # v alone, plus every subsequence ending with a smaller value
                while i > 0:
                    ways += tree[i]
                    i -= i & -i
                ways %= mod
                total += ways
                i = v
                while i <= top:
                    tree[i] = (tree[i] + ways) % mod
                    i += i & -i
            return total % mod

        exact = [0] * (max_v + 1)
        total = 0
        for d in range(max_v, 0, -1):
            cnt = increasing(by_divisor[d], max_v // d) if by_divisor[d] else 0  # all divisible by d
            cnt -= sum(exact[m] for m in range(2 * d, max_v + 1, d))  # gcd is a bigger multiple of d
            exact[d] = cnt % mod
            total = (total + exact[d] * d) % mod
        return total
