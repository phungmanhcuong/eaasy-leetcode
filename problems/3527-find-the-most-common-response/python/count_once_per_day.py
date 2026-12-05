class Solution:
    def findCommonResponse(self, responses: List[List[str]]) -> str:
        count = Counter(r for day in responses for r in set(day))  # each response once per day
        return min(count, key=lambda r: (-count[r], r))  # most common, then the smallest
