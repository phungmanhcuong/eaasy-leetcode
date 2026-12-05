class Solution:
    def maxTotalFruits(self, fruits: List[List[int]], startPos: int, k: int) -> int:
        def cost(l: int, r: int) -> int:
            """Steps to visit every position from l to r, starting at startPos."""
            lo, hi = min(l, startPos), max(r, startPos)
            return (hi - lo) + min(startPos - lo, hi - startPos)  # nearer end first, then turn back

        best = total = left = 0
        for right, (pos, amount) in enumerate(fruits):
            total += amount
            while left <= right and cost(fruits[left][0], pos) > k:
                total -= fruits[left][1]
                left += 1
            best = max(best, total)
        return best
