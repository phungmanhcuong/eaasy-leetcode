class Solution:
    def countValidWords(self, sentence: str) -> int:
        def valid(t: str) -> bool:
            if any(c.isdigit() for c in t):
                return False
            if t.count("-") > 1:
                return False
            if "-" in t:
                i = t.index("-")
                if i == 0 or i == len(t) - 1 or not t[i - 1].isalpha() or not t[i + 1].isalpha():
                    return False  # one hyphen at most, with letters on both sides
            return all(c not in "!.," for c in t[:-1])  # punctuation only at the very end

        return sum(valid(t) for t in sentence.split())
