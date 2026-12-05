class Solution:
    def countConsistentStrings(self, allowed: str, words: List[str]) -> int:
        ok = set(allowed)
        return sum(1 for w in words if set(w) <= ok)  # every letter of w is allowed
