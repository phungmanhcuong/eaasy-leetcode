class Solution:
    def findLucky(self, arr: List[int]) -> int:
        count = Counter(arr)
        return max((x for x, c in count.items() if x == c), default=-1)  # its count equals its value
