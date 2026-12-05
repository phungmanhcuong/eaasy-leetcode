class Solution:
    def bulbSwitch(self, n: int) -> int:
        count = 0
        i = 1
        while i * i <= n:
            count += 1  # bulb i * i ends up on
            i += 1
        return count
