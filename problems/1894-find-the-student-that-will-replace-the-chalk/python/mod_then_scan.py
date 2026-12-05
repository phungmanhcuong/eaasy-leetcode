class Solution:
    def chalkReplacer(self, chalk: List[int], k: int) -> int:
        left = k % sum(chalk)  # full rounds change nothing
        for i, c in enumerate(chalk):
            if left < c:
                return i
            left -= c
