class Solution:
    def divisorSubstrings(self, num: int, k: int) -> int:
        s = str(num)
        parts = (int(s[i : i + k]) for i in range(len(s) - k + 1))
        return sum(1 for p in parts if p and num % p == 0)  # 0 divides nothing
