class Solution:
    def numSquarefulPerms(self, nums: List[int]) -> int:
        a = sorted(nums)  # equal values become neighbours
        n = len(a)
        used = [False] * n

        def place(position: int, previous: int) -> int:
            if position == n:
                return 1
            count = 0
            for i in range(n):
                if used[i]:
                    continue
                if i > 0 and a[i] == a[i - 1] and not used[i - 1]:
                    continue  # the same value was already tried at this position
                if previous >= 0 and isqrt(a[previous] + a[i]) ** 2 != a[previous] + a[i]:
                    continue
                used[i] = True
                count += place(position + 1, i)
                used[i] = False
            return count

        return place(0, -1)
