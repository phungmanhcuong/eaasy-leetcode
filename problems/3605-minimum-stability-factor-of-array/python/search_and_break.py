class Solution:
    def minStable(self, nums: List[int], maxC: int) -> int:
        n = len(nums)
        table = [nums[:]]  # table[j][i]: gcd of nums[i .. i + 2^j - 1]
        while (1 << len(table)) <= n:
            prev, step = table[-1], 1 << (len(table) - 1)
            table.append([gcd(prev[i], prev[i + step]) for i in range(len(prev) - step)])

        def window_gcd(l: int, r: int) -> int:
            j = (r - l + 1).bit_length() - 1
            return gcd(table[j][l], table[j][r - (1 << j) + 1])

        def changes_needed(length: int) -> int:
            """Changes so that no stretch of more than length numbers shares a factor."""
            changes, last_change = 0, -1
            for i in range(length, n):
                start = i - length  # window of length + 1 numbers ending at i
                if start > last_change and window_gcd(start, i) >= 2:
                    changes += 1  # break it at i
                    last_change = i
            return changes

        lo, hi = 0, n
        while lo < hi:
            mid = (lo + hi) // 2
            if changes_needed(mid) <= maxC:
                hi = mid
            else:
                lo = mid + 1
        return lo
