class Solution:
    def minimumPushes(self, word: str) -> int:
        counts = sorted(Counter(word).values(), reverse=True)  # most used letters first
        return sum(c * (i // 8 + 1) for i, c in enumerate(counts))  # 8 keys per round of presses
