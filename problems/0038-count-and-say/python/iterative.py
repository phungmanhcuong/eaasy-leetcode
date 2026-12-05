class Solution:
    def countAndSay(self, n: int) -> str:
        term = "1"
        for _ in range(n - 1):
            parts = []
            i = 0
            while i < len(term):
                j = i
                while j < len(term) and term[j] == term[i]:
                    j += 1  # term[i:j] is one run of equal digits
                parts.append(f"{j - i}{term[i]}")  # "how many" then "which digit"
                i = j
            term = "".join(parts)
        return term
