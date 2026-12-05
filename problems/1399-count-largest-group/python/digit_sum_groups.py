class Solution:
    def countLargestGroup(self, n: int) -> int:
        size = Counter(sum(map(int, str(x))) for x in range(1, n + 1))  # digit sum -> how many numbers
        largest = max(size.values())
        return sum(1 for s in size.values() if s == largest)
