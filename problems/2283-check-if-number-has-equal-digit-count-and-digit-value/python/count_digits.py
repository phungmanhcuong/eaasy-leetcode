class Solution:
    def digitCount(self, num: str) -> bool:
        count = Counter(num)
        return all(count[str(i)] == int(c) for i, c in enumerate(num))  # digit i appears num[i] times
