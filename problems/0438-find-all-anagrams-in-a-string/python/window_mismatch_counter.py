class Solution:
    def findAnagrams(self, s: str, p: str) -> List[int]:
        m = len(p)
        if len(s) < m:
            return []
        balance = defaultdict(int)  # letters of the window minus letters of p
        for c in p:
            balance[c] -= 1
        unbalanced = len(balance)  # letters whose balance is not zero

        def change(letter: str, delta: int) -> int:
            """Applies the change and returns how the number of unbalanced letters moved (-1, 0 or +1)."""
            before = balance[letter] != 0
            balance[letter] += delta
            return (balance[letter] != 0) - before

        res = []
        for right, c in enumerate(s):
            unbalanced += change(c, 1)  # a letter enters the window
            if right >= m:
                unbalanced += change(s[right - m], -1)  # a letter leaves
            if right >= m - 1 and unbalanced == 0:
                res.append(right - m + 1)
        return res
