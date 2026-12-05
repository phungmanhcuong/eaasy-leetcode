class Solution:
    def maxCount(self, banned: List[int], n: int, maxSum: int) -> int:
        ban = set(banned)
        count = total = 0
        for x in range(1, n + 1):
            if x in ban:
                continue
            if total + x > maxSum:
                break  # bigger numbers would not fit either
            total += x
            count += 1
        return count
