class Solution:
    def candy(self, ratings: List[int]) -> int:
        total = 1  # the first child
        up = down = peak = 0  # current rising run, current falling run, rising run that led to the current peak
        for i in range(1, len(ratings)):
            if ratings[i] > ratings[i - 1]:
                up += 1
                down = 0
                peak = up
                total += 1 + up  # one more than the child before
            elif ratings[i] == ratings[i - 1]:
                up = down = peak = 0
                total += 1  # equal rating: no constraint, the minimum is enough
            else:
                down += 1
                up = 0
                # the falling run gets 1, 2, ..., down from its end; the peak needs one more
                # once the fall is longer than the rise that led to it
                total += down + (1 if down > peak else 0)
        return total
