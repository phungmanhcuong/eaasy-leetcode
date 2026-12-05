class Solution:
    def heightChecker(self, heights: List[int]) -> int:
        count = [0] * 101
        for h in heights:
            count[h] += 1
        mismatches = 0
        expected = 1  # the height that the sorted line has at the current position
        for h in heights:
            while count[expected] == 0:
                expected += 1
            mismatches += h != expected
            count[expected] -= 1  # one position of the sorted line is used up
        return mismatches
