class Solution:
    def getLastMoment(self, n: int, left: List[int], right: List[int]) -> int:
        # a left-moving ant at x needs x seconds, a right-moving one needs n - x
        return max(max(left, default=0), max((n - x for x in right), default=0))
