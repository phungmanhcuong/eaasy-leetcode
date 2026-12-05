class Solution:
    def minimumOperationsToMakeKPeriodic(self, word: str, k: int) -> int:
        blocks = Counter(word[i:i + k] for i in range(0, len(word), k))
        return len(word) // k - max(blocks.values())  # replace every block that is not the most common one
