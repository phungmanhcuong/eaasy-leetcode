class Solution:
    def backspaceCompare(self, s: str, t: str) -> bool:
        def next_kept(text: str, i: int) -> int:
            """The largest index <= i whose character survives, or -1."""
            skip = 0  # backspaces still waiting to delete a character
            while i >= 0:
                if text[i] == "#":
                    skip += 1
                elif skip:
                    skip -= 1  # this character is deleted
                else:
                    break
                i -= 1
            return i

        i, j = len(s) - 1, len(t) - 1
        while True:
            i, j = next_kept(s, i), next_kept(t, j)
            if i < 0 or j < 0:
                return i < 0 and j < 0  # both must run out together
            if s[i] != t[j]:
                return False
            i -= 1
            j -= 1
