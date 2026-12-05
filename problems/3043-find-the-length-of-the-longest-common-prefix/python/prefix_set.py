class Solution:
    def longestCommonPrefix(self, arr1: List[int], arr2: List[int]) -> int:
        prefixes = set()
        for x in arr1:
            while x:
                prefixes.add(x)  # x, x without its last digit, ...
                x //= 10
        best = 0
        for y in arr2:
            while y and y not in prefixes:
                y //= 10
            if y:
                best = max(best, len(str(y)))  # the longest shared prefix of y
        return best
