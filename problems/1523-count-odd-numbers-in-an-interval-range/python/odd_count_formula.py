class Solution:
    def countOdds(self, low: int, high: int) -> int:
        return (high + 1) // 2 - low // 2  # odds in 1..high minus odds in 1..low-1
