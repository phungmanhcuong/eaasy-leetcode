class Solution:
    def minFlips(self, target: str) -> int:
        flips, current = 0, "0"  # what the bits from here on look like right now
        for c in target:
            if c != current:
                flips += 1  # flip everything from here to the end
                current = c
        return flips
