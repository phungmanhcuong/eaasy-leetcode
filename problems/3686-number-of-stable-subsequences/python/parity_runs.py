class Solution:
    def countStableSubsequences(self, nums: List[int]) -> int:
        mod = 10**9 + 7
        ways = [[0, 0, 0], [0, 0, 0]]  # ways[p][r]: subsequences ending with r numbers of parity p in a row
        for x in nums:
            p, q = x % 2, 1 - x % 2
            one = 1 + ways[q][1] + ways[q][2]  # start here, or follow the other parity
            two = ways[p][1]  # a second number of the same parity in a row
            ways[p][1] = (ways[p][1] + one) % mod
            ways[p][2] = (ways[p][2] + two) % mod
        return (ways[0][1] + ways[0][2] + ways[1][1] + ways[1][2]) % mod
