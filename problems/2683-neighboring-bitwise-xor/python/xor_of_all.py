class Solution:
    def doesValidArrayExist(self, derived: List[int]) -> bool:
        x = 0
        for d in derived:
            x ^= d  # every original value is used twice, so a real array gives 0
        return x == 0
