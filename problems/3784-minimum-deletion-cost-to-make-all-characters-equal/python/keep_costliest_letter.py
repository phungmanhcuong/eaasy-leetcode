class Solution:
    def minCost(self, s: str, cost: List[int]) -> int:
        by_letter = Counter()
        for ch, c in zip(s, cost):
            by_letter[ch] += c
        return sum(cost) - max(by_letter.values())  # the letter that would cost most to delete stays
