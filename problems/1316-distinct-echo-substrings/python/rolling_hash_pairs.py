class Solution:
    def distinctEchoSubstrings(self, text: str) -> int:
        n = len(text)
        mod = (1 << 61) - 1
        base = 131
        hash_ = [0] * (n + 1)  # hash_[i]: hash of text[:i]
        power = [1] * (n + 1)
        for i, ch in enumerate(text):
            hash_[i + 1] = (hash_[i] * base + ord(ch)) % mod
            power[i + 1] = power[i] * base % mod

        def sub(a: int, b: int) -> int:
            """Hash of text[a:b]."""
            return (hash_[b] - hash_[a] * power[b - a]) % mod

        found = set()
        for half in range(1, n // 2 + 1):
            for i in range(n - 2 * half + 1):
                if sub(i, i + half) == sub(i + half, i + 2 * half):  # the two halves are equal
                    found.add((sub(i, i + 2 * half), half))  # remember the echo string itself
        return len(found)
