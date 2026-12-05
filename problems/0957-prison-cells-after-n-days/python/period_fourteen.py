class Solution:
    def prisonAfterNDays(self, cells: List[int], n: int) -> List[int]:
        cur = cells
        for _ in range((n - 1) % 14 + 1):  # after the first day the states repeat every 14 days
            cur = [0] + [int(cur[i - 1] == cur[i + 1]) for i in range(1, 7)] + [0]
        return cur
