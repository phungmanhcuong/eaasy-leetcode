class Solution:
    def countWays(self, ranges: List[List[int]]) -> int:
        ways, end = 1, -1  # end: the end of the current block
        for start, finish in sorted(ranges):
            if start > end:
                ways = ways * 2 % 1_000_000_007  # a new block: it picks a group on its own
            end = max(end, finish)
        return ways
