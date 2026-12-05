class Solution:
    def pushDominoes(self, dominoes: str) -> str:
        # sentinels: an L on the far left and an R on the far right never change anything inside
        d = list("L" + dominoes + "R")
        prev = 0  # index of the last pushed domino (or the left sentinel)
        for i in range(1, len(d)):
            if d[i] == ".":
                continue
            if d[prev] == d[i]:
                d[prev + 1:i] = d[i] * (i - prev - 1)  # L...L or R...R: everything between follows
            elif d[prev] == "R":  # R...L: they fall towards each other
                lo, hi = prev + 1, i - 1
                while lo < hi:
                    d[lo], d[hi] = "R", "L"  # if the gap is odd, the middle domino stays upright
                    lo += 1
                    hi -= 1
            # L...R: nothing between them moves
            prev = i
        return "".join(d[1:-1])
