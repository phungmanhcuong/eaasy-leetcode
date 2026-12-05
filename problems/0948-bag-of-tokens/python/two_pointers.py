class Solution:
    def bagOfTokensScore(self, tokens: List[int], power: int) -> int:
        a = sorted(tokens)
        lo, hi = 0, len(a) - 1
        score = best = 0
        while lo <= hi:
            if power >= a[lo]:
                power -= a[lo]  # a point for the lowest possible price
                lo += 1
                score += 1
                best = max(best, score)
            elif score > 0 and lo < hi:
                power += a[hi]  # a point buys the largest amount of power
                hi -= 1
                score -= 1
            else:
                break
        return best
