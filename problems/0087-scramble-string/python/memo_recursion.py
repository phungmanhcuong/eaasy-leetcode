class Solution:
    def isScramble(self, s1: str, s2: str) -> bool:
        @cache
        def scramble(a: str, b: str) -> bool:
            """Is b a scramble of a?"""
            if a == b:
                return True
            if sorted(a) != sorted(b):
                return False  # different letters: no split can help
            n = len(a)
            for k in range(1, n):
                # split a after k letters; the two pieces stay in order, or are swapped
                if scramble(a[:k], b[:k]) and scramble(a[k:], b[k:]):
                    return True
                if scramble(a[:k], b[n - k:]) and scramble(a[k:], b[:n - k]):
                    return True
            return False

        return scramble(s1, s2)
