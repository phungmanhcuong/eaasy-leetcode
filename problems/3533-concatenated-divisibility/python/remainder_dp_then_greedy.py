class Solution:
    def concatenatedDivisibility(self, nums: List[int], k: int) -> List[int]:
        a = sorted(nums)  # try smaller numbers first
        n = len(a)
        shift = [pow(10, len(str(x)), k) for x in a]  # appending x multiplies the old value by 10^digits
        full = (1 << n) - 1

        @lru_cache(None)
        def can(mask: int, r: int) -> bool:
            """Can the unused numbers follow a prefix with remainder r and end divisible by k?"""
            if mask == full:
                return r == 0
            return any(can(mask | 1 << i, (r * shift[i] + a[i]) % k)
                       for i in range(n) if not mask >> i & 1)

        if not can(0, 0):
            return []
        res, mask, r = [], 0, 0
        for _ in range(n):
            for i in range(n):
                if not mask >> i & 1:
                    nr = (r * shift[i] + a[i]) % k
                    if can(mask | 1 << i, nr):  # the smallest number that keeps it possible
                        res.append(a[i])
                        mask |= 1 << i
                        r = nr
                        break
        return res
