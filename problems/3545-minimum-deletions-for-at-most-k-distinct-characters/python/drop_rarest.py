class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        counts = sorted(Counter(s).values())  # rarest letters first
        return sum(counts[:max(0, len(counts) - k)])  # remove every copy of the rarest extra letters
