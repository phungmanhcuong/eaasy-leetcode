class Solution:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        m = len(s1)
        if len(s2) < m:
            return False
        balance = defaultdict(int)  # letters of the window minus letters of s1
        for c in s1:
            balance[c] -= 1
        unbalanced = len(balance)

        def change(letter: str, delta: int) -> int:
            """Applies the change and returns how the number of unbalanced letters moved (-1, 0 or +1)."""
            before = balance[letter] != 0
            balance[letter] += delta
            return (balance[letter] != 0) - before

        for right, c in enumerate(s2):
            unbalanced += change(c, 1)  # a letter enters the window
            if right >= m:
                unbalanced += change(s2[right - m], -1)  # a letter leaves
            if unbalanced == 0:
                return True  # the window has exactly the letters of s1
        return False
