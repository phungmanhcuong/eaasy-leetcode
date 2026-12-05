class Solution:
    def kthCharacter(self, k: int, operations: List[int]) -> str:
        pos = k - 1  # 0-based position
        shift = sum(op for i, op in enumerate(operations) if pos >> i & 1)  # second halves we are in
        return chr(97 + shift % 26)
