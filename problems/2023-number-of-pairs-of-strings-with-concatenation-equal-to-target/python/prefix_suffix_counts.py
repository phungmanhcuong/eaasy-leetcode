class Solution:
    def numOfPairs(self, nums: List[str], target: str) -> int:
        count = Counter(nums)
        pairs = 0
        for cut in range(1, len(target)):
            a, b = target[:cut], target[cut:]
            # ordered pairs of different positions: equal texts cannot pair a string with itself
            pairs += count[a] * (count[a] - 1) if a == b else count[a] * count[b]
        return pairs
